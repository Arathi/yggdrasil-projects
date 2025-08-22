import type { Profile } from "./profile";
import type { User } from "./user";

export interface Request {
  agent: Agent;

  /**
   * 用户名
   * Can be an email address or player name for unmigrated accounts
   */
  username: string;

  /**
   * 密码
   */
  password: string;

  /**
   * 客户端随机生成，UUID
   *
   * optional
   */
  clientToken?: string;

  /**
   * optional
   */
  requestUser?: boolean;
}

export interface Response {
  /**
   * 如果请求报文的requireUser为true，这个字段非空
   */
  user?: User;

  /**
   * 与请求报文的clientToken相同
   */
  clientToken: string;

  /**
   * 服务端生成，JWT
   */
  accessToken: string;

  /**
   * 有效档案
   */
  availableProfiles: Profile[];

  /**
   * 当前选择档案
   */
  selectedProfile: Profile;
}

export interface Agent {
  /**
   * （游戏）名称
   *
   * defaults to Minecraft
   */
  name: string;

  /**
   * 版本号
   *
   * 一般是1
   */
  version: number;
}
