class EChartsElement extends HTMLElement {
  constructor() {
    super();
    this._theme = 'light';
    this._options = null;
    this.chart = null;
    this.resizeObserver = null;
  }

  static get observedAttributes() {
    return ['options', 'theme', 'loading'];
  }

  connectedCallback() {
    this.attachShadow({ mode: 'open' });
    this.shadowRoot.innerHTML = `
      <style>
        :host { display: block; width: 100%; height: 100%; }
        .chart-container { width: 100%; height: 100%; min-height: 500px; }
      </style>
      <div class="chart-container"></div>
    `;
    this.initChart();
  }

  initChart() {
    const container = this.shadowRoot.querySelector('.chart-container');
    if (!container) return;

    import('https://cdn.jsdelivr.net/npm/echarts@6.0.0/dist/echarts.esm.min.js')
      .then(echarts => {
        this.chart = echarts.init(container, this._theme);
        if (this._options) {
          this.chart.setOption(this._options);
        }
        this.setupResizeObserver();
      });
  }

  attributeChangedCallback(name, oldValue, newValue) {
    if (oldValue === newValue) return;

    switch (name) {
      case 'options':
        this._options = JSON.parse(newValue);
        if (this.chart) this.chart.setOption(this._options);
        break;
      case 'theme':
        this._theme = newValue;
        this.reinitChart();
        break;
      case 'loading':
        this.toggleLoading(newValue);
        break;
    }
  }

  toggleLoading(loading) {
    if (!this.chart) return;
    
    if (loading === 'true') {
      this.chart.showLoading();
    } else {
      this.chart.hideLoading();
    }
  }

  reinitChart() {
    if (this.chart) {
      this.chart.dispose();
      this.initChart();
    }
  }

  setupResizeObserver() {
    this.resizeObserver = new ResizeObserver(() => {
      if (this.chart) this.chart.resize();
    });
    this.resizeObserver.observe(this.shadowRoot.querySelector('.chart-container'));
  }

  disconnectedCallback() {
    if (this.resizeObserver) this.resizeObserver.disconnect();
    if (this.chart) this.chart.dispose();
  }
}

if (!customElements.get('echarts-wc')) {
  customElements.define('echarts-wc', EChartsElement);
}