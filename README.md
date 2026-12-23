<div align="center">

<img src="docs/imagens/icone.png" width="128" alt="Ícone do Diversão com Bandeiras: uma coruja em forma de pino de mapa segurando uma bandeira">

# Diversão com Bandeiras

**Conheça o mundo, uma bandeira por vez.** 🌍

Um jogo de geografia para celular, rápido e viciante, com bandeiras, capitais e cores dos 197 países do mundo.
Feito com carinho pela **Wox 404**.

[![Gerar APK](https://github.com/NERGAW/diversao-com-bandeiras/actions/workflows/apk.yml/badge.svg)](https://github.com/NERGAW/diversao-com-bandeiras/actions/workflows/apk.yml)
[![Última versão](https://img.shields.io/github/v/release/NERGAW/diversao-com-bandeiras?label=baixar%20APK&color=6c3ce0)](https://github.com/NERGAW/diversao-com-bandeiras/releases/latest)
![Plataforma](https://img.shields.io/badge/plataforma-Android-58cc02)
![Offline](https://img.shields.io/badge/funciona-100%25%20offline-ff9f1c)
[![Licença MIT](https://img.shields.io/badge/licen%C3%A7a-MIT-3a86ff)](LICENSE)

<img src="docs/imagens/banner.jpg" width="720" alt="Banner do jogo com mosaico de bandeiras">

</div>

---

## 📱 Telas

<div align="center">
<img src="docs/imagens/tela-1.jpg" width="200" alt="Tela inicial com os modos de jogo">
<img src="docs/imagens/tela-2.jpg" width="200" alt="Questão do modo Qual é o país">
<img src="docs/imagens/tela-3.jpg" width="200" alt="Álbum de bandeiras">
<br>
<img src="docs/imagens/tela-4.jpg" width="200" alt="Ficha de um país com curiosidade">
<img src="docs/imagens/tela-5.jpg" width="200" alt="Perfil com conquistas">
<img src="docs/imagens/tela-6.jpg" width="200" alt="Modo Relâmpago">
</div>

## ✨ O que tem no jogo

| | |
|---|---|
| 🎯 **6 modos** | Qual é o país?, Ache a bandeira, Capitais, De quem é a capital?, Cores da bandeira e Relâmpago |
| 🗺️ **Regiões** | Mundo todo, cada continente ou hemisfério Norte e Sul |
| 🔥 **3 dificuldades** | No Difícil, as bandeiras são parecidas e você tem 10 segundos |
| ⚡ **Relâmpago** | 60 segundos: acerto dá +3 s, erro tira 10 s |
| 📒 **Álbum** | Acerte para desbloquear cada bandeira e ler uma curiosidade do país |
| 🏆 **22 conquistas** | Com barra de progresso e dica de como conseguir |
| 👤 **Perfil** | Foto com recorte, apelido, idade, nacionalidade e bio |
| 🎵 **Sons** | Música de menu e de partida com instrumentos reais, mais efeitos de acerto e erro |
| 🌙 **Temas** | Claro, escuro ou igual ao celular |
| 📴 **Offline** | Sem internet, sem anúncios e sem coleta de dados |

## 📥 Quero jogar

Baixe o APK mais recente em **[Releases](https://github.com/NERGAW/diversao-com-bandeiras/releases/latest)** e instale no Android.
O Android vai pedir para permitir instalar de fontes desconhecidas: é normal para apps fora da loja.

## 🛠️ Quero mexer no código

O jogo é uma página web (HTML, CSS e JavaScript puros, sem framework) empacotada como app Android com o [Capacitor](https://capacitorjs.com).

### Rodar no navegador

```bash
cd www
npx serve .          # ou qualquer servidor estático
```

Abra o endereço que aparecer. Pronto, dá para testar tudo no navegador do computador.

### Gerar o app Android

Você precisa de **Node.js 22+** e, para compilar no seu PC, do **Android Studio**.

```bash
npm install
npx cap sync android     # copia a pasta www para o projeto Android
npx cap open android     # abre no Android Studio; depois é só clicar em ▶
```

**Sem PC?** Não tem problema: todo `push` na branch `main` roda o GitHub Actions, que gera o APK e publica em **Releases** sozinho.

## 🗂️ Como o projeto é organizado

```
diversao-com-bandeiras/
├── www/                      ← o jogo de verdade (é aqui que você vai mexer)
│   ├── index.html            ← telas, estilo e lógica, tudo em um arquivo
│   ├── paises.json           ← 197 países: nome, capital, região, hemisfério, cores e bandeira em SVG
│   ├── curiosidades.json     ← uma curiosidade por país
│   ├── sons/                 ← músicas e efeitos em MP3
│   └── fonts/                ← fonte Nunito, embutida para funcionar offline
├── android/                  ← projeto Android gerado pelo Capacitor
├── assets/                   ← ícone e tela de abertura de onde saem as imagens do Android
├── docs/                     ← imagens deste README e política de privacidade
├── .github/workflows/apk.yml ← automação que gera o APK
└── capacitor.config.json     ← nome e identificador do app
```

### Receitas rápidas

- **Corrigir ou adicionar uma curiosidade:** edite `www/curiosidades.json`. A chave é o código do país com 2 letras (`"BR"`, `"JP"`…).
- **Trocar o nome ou a capital de um país:** edite o país em `www/paises.json`.
- **Criar uma conquista nova:** procure por `const C=[` em `www/index.html` e copie uma linha. Depois adicione a dica em `const DICA=`.
- **Mudar cores do tema:** as variáveis ficam no começo do `<style>`, em `:root`.
- **Mudar tempo do Relâmpago:** procure por `3000:-10000` (acerto +3 s, erro −10 s).

## 🤝 Contribuir

Ideias, correções e novos modos são muito bem-vindos! Leia o **[guia de contribuição](CONTRIBUTING.md)** antes de começar.
Achou um país com nome, capital ou curiosidade errada? Abra uma [issue](https://github.com/NERGAW/diversao-com-bandeiras/issues/new/choose): é a contribuição mais fácil e uma das mais úteis.

## 📜 Licença e créditos

O código está sob a **[licença MIT](LICENSE)**: você pode usar, copiar, modificar e distribuir, inclusive comercialmente, desde que mantenha o aviso de licença.

O nome **Wox 404**, a coruja da Wox 404 e o ícone do Diversão com Bandeiras são marcas da Wox 404 e **não** entram na licença MIT. Se você publicar a sua própria versão, use outro nome e outro ícone.

As bandeiras, a fonte e os instrumentos usados nas músicas vêm de projetos abertos, listados em **[CREDITOS.md](CREDITOS.md)**.

<div align="center">

---

Feito no Brasil 🇧🇷 por **[Wox 404](https://github.com/NERGAW)** · [Política de privacidade](docs/politica-de-privacidade.html)

</div>
