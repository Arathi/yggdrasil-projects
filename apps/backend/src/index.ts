import Fastify from "fastify";

import authenticateRoutes from "./routes/authenticate";

const server = Fastify({
  logger: true,
});

server.register(authenticateRoutes);

server.listen({ port: 25082 }, (err, address) => {
  if (err) {
    console.error(err);
    process.exit(1);
  }
  console.info(`Yggdrasil Server Listening at ${address}`);
});
