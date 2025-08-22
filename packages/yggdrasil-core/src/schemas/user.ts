export interface User {
  /**
   * 用户名，一般是注册邮箱
   *
   * will be account username for legacy accounts
   */
  username: string;

  /**
   * 属性
   */
  properties: Property[];

  /**
   * This is the remoteID for the user
   */
  id: string;
}

export interface Property {
  /**
   * 属性名
   */
  name: string;

  /**
   * 属性值
   */
  value: string;
}
