import { DataTypes } from "sequelize";
import sequelize from "./sequelize";

export const Profile = sequelize.define("Profile", {
  id: { type: DataTypes.UUIDV4, primaryKey: true },
  userId: { type: DataTypes.UUIDV4, allowNull: false },
  name: { type: DataTypes.STRING, allowNull: false },
});
