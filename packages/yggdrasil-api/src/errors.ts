export interface YggdrasilError {
  status: number;
  error: string;
  cause?: string;
  message: string;
}

export const errors: YggdrasilError[] = [
  // 不支持的 MediaType
  {
    status: 415,
    error: "Unsupported Media Type",
    message:
      "The server is refusing to service the request because the entity of the request is in a format not supported by the requested resource for the requested method",
  },

  // 不允许该方法
  {
    status: 405,
    error: "Method Not Allowed",
    message:
      "The method specified in the request is not allowed for the resource identified by the request URI",
  },

  // 404未找到
  {
    status: 404,
    error: "Not Found",
    message: "The server has not found anything matching the request URI",
  },

  // 账户已迁移
  {
    status: 410,
    error: "GoneException",
    message: "Migrated",
  },

  // 禁止
  {
    status: 403,
    error: "ForbiddenOperationException",
    message: "Forbidden",
  },

  // 认证失败，用户名或密码错误
  {
    status: 403,
    error: "ForbiddenOperationException",
    message: "Invalid credentials. Invalid username or password.",
  },

  //
  {
    status: 403,
    error: "ForbiddenOperationException",
    message: "Invalid credentials. Legacy account is non-premium account.",
  },

  // 账户已迁移，用户名使用邮箱
  {
    status: 403,
    error: "ForbiddenOperationException",
    cause: "UserMigratedException",
    message: "Invalid credentials. Account migrated, use email as username.",
  },

  // Token 不存在
  {
    status: 403,
    error: "TooManyRequestsException",
    message: "Token does not exist",
  },

  // 无效的 Token
  {
    status: 403,
    error: "ForbiddenOperationException",
    message: "Invalid token",
  },

  // 无效的 Token
  {
    status: 429,
    error: "ForbiddenOperationException",
    message: "Invalid token.",
  },
];
