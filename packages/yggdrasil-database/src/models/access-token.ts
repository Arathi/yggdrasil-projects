import { DataTypes } from "sequelize";
import sequelize from "./sequelize";

export const AccessToken = sequelize.define("AccessToken", {
  id: { type: DataTypes.UUIDV4, primaryKey: true },
  userId: { type: DataTypes.UUIDV4, allowNull: false },
  clientToken: { type: DataTypes.UUIDV4, allowNull: true },
});
