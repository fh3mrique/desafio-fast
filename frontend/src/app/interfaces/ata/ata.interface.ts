import { IColaborador } from "./colaboradores.interface"
import { IWorkshop } from "./workshop.interface"

export interface IAta {
  id: number
  workshop: IWorkshop
  colaboradores: IColaborador[]
}