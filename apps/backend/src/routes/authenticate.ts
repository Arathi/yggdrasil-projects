import { type Domains, Schemas } from "@amcs/yggdrasil-core";
import type { FastifyInstance } from "fastify";
import { v4 as UUID } from "uuid";

// import type { User } from "../domains/user";
// import type { Request, Response } from "../schemas/authenticate";
// import type { Profile as YggdrasilProfile } from "../schemas/profile";
// import type { User as YggdrasilUser } from "../schemas/user";

const users: User[] = [
  {
    id: "44e23d0f-9b24-409e-bc36-6526cdfa92c2",
    name: "arathi@undsf.com",
    password: "abcd1234",
  },
  {
    id: "00a5dad7-0ed3-47e3-943d-2369231c2039",
    name: "bison@163.com",
    password: "qq123123",
    profile: "d9677397-6290-4442-b091-236d34410776",
  },
  {
    id: "bc913308-9429-40b3-a26c-426a0706b0a8",
    name: "custodian@google.com",
    password: "Cu5t0d1An",
    profile: "55234016-5b72-4fc1-b6eb-d15ce9f116b8",
  },
];

const profiles: Profile[] = [
  {
    id: "ef88185f-8d44-4b6d-9ac4-c08666efd138",
    userId: "44e23d0f-9b24-409e-bc36-6526cdfa92c2",
    name: "ArathiRin",
  },
  {
    id: "d9677397-6290-4442-b091-236d34410776",
    userId: "00a5dad7-0ed3-47e3-943d-2369231c2039",
    name: "Bison",
  },
  {
    id: "418ceaa2-f187-41a1-92c6-0584c1fbe211",
    userId: "00a5dad7-0ed3-47e3-943d-2369231c2039",
    name: "BisonDuo",
  },
  {
    id: "b200349b-000d-4611-90d3-71eee2e9a32b",
    userId: "bc913308-9429-40b3-a26c-426a0706b0a8",
    name: "Custodian",
  },
  {
    id: "9b05b82e-7aa8-479c-86a1-6a80f76928d0",
    userId: "bc913308-9429-40b3-a26c-426a0706b0a8",
    name: "CustodianNebnizilla",
  },
  {
    id: "55234016-5b72-4fc1-b6eb-d15ce9f116b8",
    userId: "bc913308-9429-40b3-a26c-426a0706b0a8",
    name: "CustodianRin",
  },
];

async function routes(fastify: FastifyInstance, options: any) {
  fastify.post("/authenticate", (request, reply) => {
    const body = request.body as Request;

    const exists = users.find((u) => u.name === body.username);
    if (exists === undefined) {
      return {
        error: "用户不存在",
        cause: "用户不存在",
        errorMessage: "用户不存在",
      };
    }

    if (exists.password !== body.password) {
      return {
        error: "密码错误",
        cause: "密码错误",
        errorMessage: "密码错误",
      };
    }

    let user: YggdrasilUser | undefined;
    if (body.requestUser) {
      const properties: YggdrasilUser["properties"] = [
        {
          name: "preferredLanguage",
          value: "zh-cn",
        },
        {
          name: "registrationCountry",
          value: "CN",
        },
      ];
      user = {
        username: exists.name,
        properties,
        id: exists.id,
      };
    }

    const userProfiles = profiles.filter((p) => p.userId === exists.id);

    const clientToken = body.clientToken ?? UUID().toString();
    const jwt = UUID().toString();
    const accessToken = jwt;
    const availableProfiles = userProfiles.map(
      (p) =>
        ({
          name: p.name,
          id: p.id,
        }) satisfies YggdrasilProfile,
    );
    const selectedProfile =
      availableProfiles.find((p) => p.id === exists.profile) ??
      availableProfiles[0];

    return {
      user,
      clientToken,
      accessToken,
      availableProfiles,
      selectedProfile,
    } satisfies Response;
  });
}

export default routes;
