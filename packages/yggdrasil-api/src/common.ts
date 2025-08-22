export interface BasicRequest {
  accessToken: string;
  clientToken?: string;
}

export interface Agent {
  name: string;
  version: number;
}

export interface User {
  username: string;
  id: string;
  properties: Property[];
}

export interface Property {
  name: string;
  value: string;
}

export interface Profile {
  name: string;
  id: string;
}
