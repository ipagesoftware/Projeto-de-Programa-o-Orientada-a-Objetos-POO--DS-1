# Projeto-em-Java-de-Programa-o-Orientada-a-Objetos-POO--DS-1
O projeto consiste no desenvolvimento de um sistema em Java, com temática de livre

# 💻 Projeto de Programação Orientada a Objetos (POO)

## 📚 Sobre o Projeto

Este projeto foi desenvolvido como parte das atividades acadêmicas do **Módulo 1 do curso de Desenvolvimento de Software**, sob orientação do Professor **Vinícios**.

O objetivo principal é colocar em prática os conhecimentos adquiridos sobre **Programação Orientada a Objetos (POO)**, explorando seus conceitos fundamentais e desenvolvendo habilidades relacionadas à lógica de programação, estruturação de código e resolução de problemas.

## 👥 Equipe de Desenvolvimento

O projeto foi desenvolvido de forma colaborativa pelos seguintes integrantes:

- **Irã**
- **Polaris**
- **Diógenes Dias**

A equipe buscou compartilhar conhecimentos, trocar experiências e trabalhar em conjunto para alcançar os objetivos propostos.

## 🎯 Objetivos

- Aplicar os conceitos fundamentais da Programação Orientada a Objetos.
- Desenvolver o raciocínio lógico e a capacidade de resolução de problemas.
- Praticar a organização e a estruturação de projetos de software.
- Estimular o trabalho em equipe e a colaboração.
- Consolidar os conhecimentos adquiridos durante o módulo.

## 🚧 Status do Projeto

**Em desenvolvimento.**

É importante destacar que o projeto ainda não se encontra totalmente concluído. Apesar disso, todos os integrantes da equipe se dedicaram à sua construção, enfrentando desafios, buscando soluções e colocando em prática os conhecimentos adquiridos ao longo das aulas.

Reconhecemos que existem funcionalidades e melhorias que ainda podem ser implementadas. No entanto, cada etapa desenvolvida representa um avanço significativo em nosso processo de aprendizagem.

## 🤝 Nosso Compromisso

Mais do que entregar um projeto finalizado, nosso propósito foi aproveitar esta oportunidade para aprender, experimentar, compartilhar conhecimentos e evoluir como futuros profissionais da área de tecnologia.

Acreditamos que o desenvolvimento de software vai muito além de escrever código: envolve dedicação, persistência, colaboração e, principalmente, disposição para aprender com os erros e superar desafios.

## 🙏 Agradecimentos

Agradecemos ao **Professor Vinícios** pela orientação, pelos ensinamentos e pela oportunidade de desenvolver este trabalho.

Este projeto representa mais um passo em nossa jornada de aprendizado no desenvolvimento de software.

---

**Equipe:** Irã | Polaris | Diógenes Dias

**Curso:** Desenvolvimento de Software  
**Módulo:** 1  
**Disciplina:** Programação Orientada a Objetos (POO)

*Desenvolvido com dedicação, colaboração e vontade de aprender! 🚀*


# RH Fácil - Gestão de Funcionários (Java 17+)

Compilar e executar:
    javac -d out $(find src -name "*.java")
    java -cp out rh.view.Main

## Estrutura
- model:      Funcionario (abstrata) -> Gerente, Desenvolvedor, Estagiario, Vendedor | Bonificavel
- repository: FuncionarioRepository (lista em memória)
- service:    FuncionarioService (regras: cadastrar, buscar, remover, transferir, folha, relatório)
- exception:  RhException -> ValidacaoException, FuncionarioNaoEncontradoException
- view:       Main (menu de console)

## Teste rápido (dados de exemplo)
Ana 9300,00 | Bruno 5900,00 | Carla 1500,00 | Diego 3700,00 | Folha total 20400,00
