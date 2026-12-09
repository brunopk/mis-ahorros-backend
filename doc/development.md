# Development

## OpenSpec

**To use [OpenSpec](https://github.com/Fission-AI/OpenSpec/) install `@fission-ai/openspec@latest` globally with `npm` :**

```bash
npm install -g @fission-ai/openspec@latest
```

**To install the OpenSpec skills in `.claude` directory :**

```bash
openspec init
```

For more information about how to install OpenSpec refer to the [Quick Start](https://github.com/Fission-AI/openspec#quick-start) of the official documentation.

**To update OpenSpec skills :**

Update the `@fission-ai/openspec` module :

```bash
npm install -g @fission-ai/openspec@latest
```

And then refresh the generated skills :

```bash
openspec update
```

**To know which OpenSpec command to use (e.g. `/opsx:continue`) at each step :**

See the [Workflow at a Glance](https://github.com/Fission-AI/OpenSpec/blob/main/docs/workflows.md#workflow-at-a-glance) section of OpenSpec's `workflows.md`. It shows which command to run in Claude Code at each stage of a change.


## Spring properties

It's recommended to install [Spring Boot Assistant](https://plugins.jetbrains.com/plugin/17747-spring-boot-assistant) plugin on IntelliJ IDEA for YAML autocompletion.
