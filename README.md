# AnunciosLocVersaoWeb
Aplicação web (PWA) de anúncios baseados em localização, com entrega centralizada (servidor) e descentralizada (WebRTC peer-to-peer). Projecto de Aplicações Móveis, ISPTEC 2025-26.
# 📍 AnunciosLoc Web

**Sistema de Anúncios baseado em Localização, versão Web (PWA)**

Aplicação web progressiva que funciona como um "post-it" digital: o utilizador
publica uma mensagem num local (ex.: "Largo da Independência") e quem passar por
lá recebe uma notificação e pode ler o anúncio.

> Baseado no projecto **AnunciosLoc** da unidade curricular **Aplicações Móveis**
> — Engenharia Informática, **ISPTEC**, ano lectivo 2025-26.

🔗 **Demo:** _(link após deploy)_

---

## 📖 Sobre o projecto

Os locais são definidos por:
- **Coordenadas GPS** (latitude, longitude, raio em metros), obtidas via Geolocation API
- **Códigos de beacon** (identificadores simulados, ex.: `zap-pontolargoX`)

### Modos de entrega

| Modo | Descrição |
|------|-----------|
| **Centralizado** | Mensagens passam pelo servidor, que compara a localização dos clientes (enviada periodicamente via HTTP/WebSocket) com as políticas e notifica os destinatários. |
| **Descentralizado** | O publicador entrega a mensagem directamente aos utilizadores próximos através de **WebRTC DataChannels** (o servidor só faz sinalização). |

### Políticas de publicação
- Tipo: **whitelist** ou **blacklist**
- Restrição por pares chave-valor do perfil (ex.: `Profissao = Estudante`)
- Janela de tempo de visibilidade

---

## ✨ Funcionalidades

### Básicas
- [ ] F1. Registar utilizador
- [ ] F2. Login / Logout (sessões com ID)
- [ ] F3. Listar / Criar / Remover locais
- [ ] F4. Registar / Remover anúncio
- [ ] F5. Visualizar anúncio
- [ ] F6. Editar perfil e listar chaves de perfil
- [ ] Entrega centralizada
- [ ] Entrega descentralizada (WebRTC)

### Avançadas
- [ ] Roteamento por mulas (retransmissão de um salto)
- [ ] Segurança (HTTPS/TLS, assinatura digital das mensagens via Web Crypto API)

### Extras da versão web
- [ ] PWA instalável (manifest + Service Worker)
- [ ] Funcionamento offline com IndexedDB
- [ ] Notificações do navegador

---

## 🏗️ Arquitectura

```
┌────────────────┐  HTTPS / WebSocket  ┌──────────────────┐
│ Cliente Web    │ ◄─────────────────► │ Servidor         │
│ (PWA)          │                     │ API + Sinalização│
└───────┬────────┘                     └──────────────────┘
        │ WebRTC (P2P)
┌───────▼────────┐
│ Outros clientes│
└────────────────┘
```

```
anunciosloc-web/
├── client/     # Frontend (PWA)
├── server/     # Backend (API REST + WebSocket)
├── docs/       # Relatórios, wireframes, diagramas
└── README.md
```

---

## 🛠️ Tecnologias

- **Frontend:** HTML, CSS, JavaScript (PWA)
- **Backend:** _(ex.:Angular e Java/Spring)_
- **Tempo real:** WebSocket
- **P2P:** WebRTC
- **Segurança:** TLS, Web Crypto API
- **Armazenamento:** IndexedDB (cliente), _(BD no servidor)_

---

## 🚀 Como executar

```bash
# Servidor
cd server
# instalar dependências e arrancar

# Cliente
cd client
# servir em https://localhost (necessário para Geolocation e WebRTC)
```
