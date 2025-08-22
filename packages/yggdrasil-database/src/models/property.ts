import { DataTypes } from "sequelize";
import sequelize from "./sequelize";

export const Property = sequelize.define("Property", {
  userId: { type: DataTypes.UUIDV4, allowNull: false, primaryKey: true },
  name: { type: DataTypes.STRING, allowNull: false, primaryKey: true },
  value: { type: DataTypes.STRING, allowNull: false },
});
