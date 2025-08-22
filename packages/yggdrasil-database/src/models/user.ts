import { DataTypes } from "sequelize";
import sequelize from "./sequelize";

export const User = sequelize.define("User", {
  id: { type: DataTypes.UUIDV4, primaryKey: true },
  username: { type: DataTypes.STRING, allowNull: false },
  password: { type: DataTypes.STRING, allowNull: false },
  profile: { type: DataTypes.UUIDV4 },
});
