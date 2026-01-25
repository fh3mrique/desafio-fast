import { IAta } from "../interfaces/ata/ata.interface";


export const AtasList: IAta[] = [
  {
    id: 1,
    workshop: {
      id: 101,
      nome: "Clean Code na Prática",
      dataRealizacao: "2025-01-16",
      descricao: "Refatoração guiada por legibilidade, nomes e responsabilidades."
    },
    colaboradores: [
      { id: 1, nome: "Ana Beatriz" },
      { id: 2, nome: "Bruno Henrique" },
      { id: 3, nome: "Carla Souza" }
    ]
  },
  {
    id: 2,
    workshop: {
      id: 102,
      nome: "Spring Boot Observability",
      dataRealizacao: "2025-04-17",
      descricao: "Logs estruturados, métricas e tracing com OpenTelemetry."
    },
    colaboradores: [
      { id: 2, nome: "Bruno Henrique" },
      { id: 4, nome: "Daniela Lima" },
      { id: 5, nome: "Eduardo Silva" }
    ]
  },
  {
    id: 3,
    workshop: {
      id: 103,
      nome: "Angular Forms e Validação",
      dataRealizacao: "2025-07-17",
      descricao: "Reactive Forms, validators customizados e UX de formulários."
    },
    colaboradores: [
      { id: 1, nome: "Ana Beatriz" },
      { id: 6, nome: "Fernanda Rocha" },
      { id: 7, nome: "Gabriel Alves" }
    ]
  },
  {
    id: 4,
    workshop: {
      id: 104,
      nome: "SQL Performance Essentials",
      dataRealizacao: "2025-10-16",
      descricao: "Índices, planos de execução e anti-patterns comuns."
    },
    colaboradores: [
      { id: 5, nome: "Eduardo Silva" },
      { id: 8, nome: "Helena Martins" },
      { id: 9, nome: "Igor Santos" }
    ]
  },
  {
    id: 5,
    workshop: {
      id: 105,
      nome: "Testes com JUnit e Mockito",
      dataRealizacao: "2026-01-15",
      descricao: "TDD, mocks, stubs e boas práticas de testes."
    },
    colaboradores: [
      { id: 1, nome: "Ana Beatriz" },
      { id: 4, nome: "Daniela Lima" },
      { id: 10, nome: "João Pedro" }
    ]
  }
];
