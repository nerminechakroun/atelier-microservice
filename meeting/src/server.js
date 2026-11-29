const app = require('./app');
const { Eureka } = require('eureka-js-client');

const PORT = Number(process.env.PORT) || 8083;

const eureka = new Eureka({
  instance: {
    app: 'MEETING',

    // Instance unique selon le port
    instanceId: `localhost:meeting:${PORT}`,

    hostName: 'localhost',
    ipAddr: '127.0.0.1',

    port: {
      '$': PORT,
      '@enabled': 'true'
    },

    vipAddress: 'MEETING',

    // Health check
    healthCheckUrl: `http://localhost:${PORT}/health`,

    // Quand on clique sur l'instance dans Eureka
    statusPageUrl: `http://localhost:${PORT}/info`,

    // Page d'accueil
    homePageUrl: `http://localhost:${PORT}/`,

    dataCenterInfo: {
      '@class': 'com.netflix.appinfo.InstanceInfo$DefaultDataCenterInfo',
      name: 'MyOwn'
    }
  },

  eureka: {
    host: 'localhost',
    port: 8761,
    servicePath: '/eureka/apps/',
    registerWithEureka: true,
    fetchRegistry: true
  },

  requestMiddleware: (requestOpts, done) => {
    requestOpts.auth = {
      user: 'admin',
      password: '1234'
    };

    done(requestOpts);
  }
});

app.listen(PORT, () => {
  console.log(`Meeting microservice running on http://localhost:${PORT}`);
  console.log(`Health: http://localhost:${PORT}/health`);
  console.log(`Info: http://localhost:${PORT}/info`);
  console.log(`Swagger UI: http://localhost:${PORT}/swagger-ui`);

  eureka.start((error) => {
    if (error) {
      console.error('Erreur Eureka:', error);
    } else {
      console.log(`MEETING enregistré dans Eureka sur le port ${PORT}`);
    }
  });
});