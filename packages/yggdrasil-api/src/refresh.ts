import type { BasicRequest, Profile, User } from "./common";

export interface Request extends BasicRequest {
  selectedProfile?: Profile;
  requestUser?: boolean;
}

export interface Response {
  accessToken: string;
  clientToken: string;
  selectedProfile: Profile;
  user?: User;
}
