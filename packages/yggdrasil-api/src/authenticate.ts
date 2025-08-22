import type { Agent, Profile, User } from "./common";

export interface Request {
  agent: Agent;
  username: string;
  password: string;
  clientToken?: string;
  requestUser?: boolean;
}

export interface Response {
  user?: User;
  clientToken: string;
  accessToken: string;
  availableProfiles: Profile[];
  selectedProfile: Profile;
}
