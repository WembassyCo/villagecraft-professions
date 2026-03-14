# VillageCraft - Gameplay Guide

## Quick Start

### Step 1: Get a Profession Token

Craft a **Profession Token** (your entry into the villager economy):
```
[I][E][I]
[E][P][E]  = Profession Token
[I][E][I]
```
- I = Iron Ingot
- E = Emerald
- P = Paper

### Step 2: Assign Base Profession

**Give Profession Token to unemployed villager** → Becomes **Worker**

Alternatively:
- **Give Tradesman Helmet** → Becomes **Tradesman** (combat path)

### Step 3: Level Up Your Villager

Villagers gain XP through:
- Trading with them
- Completing their work tasks
- Time spent in their profession

**Level thresholds:**
- Level 1: Start
- Level 2: 50 XP
- Level 3: 150 XP (needed for advancement)
- Level 4: 300 XP
- Level 5: Max

### Step 4: Advance Profession

**Requires:** Level 3 + Specific Item

**Examples:**
| From | To | Requires |
|------|-----|----------|
| Worker | Merchant | Chest + 3 days work |
| Worker | Miner | Iron Pick (masterwork) |
| Worker | Carpenter | Lumberjack Tools |
| Brawler | Footman | Iron Sword Upgrade |
| Brawler | Marksman | Bow |
| Merchant | Trader | Emerald Block |
| Merchant | Manager | Notebook |

---

## Profession Trees

### COMBAT PATH (Tradesman)
```
Unemployed → Tradesman → Brawler
                              ├── Footman → Knight → Captain
                              ├── Marksman → Ranger
                              ├── Cleric
                              ├── Druid
                              ├── Rogue
                              └── Mage
```

**Best for:** Defense, military units, dungeon crawling support

### ECONOMY PATH (Merchant Branch)
```
Worker → Merchant
            ├── Trader
            ├── Caravaner → Diplomat
            └── Manager → Outpost Liaison → Mayor
```

**Best for:** Trade, village management, unlocking rare items

### CRAFTING PATH (Production)
```
Worker → Architect → Builder
       → Carpenter
       → Mason
       → Blacksmith → Engineer / Redstone Engineer
       → Potter
       → Cook → Brewmaster
```

**Best for:** Building, automation, item production

### AGRICULTURE PATH
```
Worker → Veteran Farmer → Herbalist / Bee Keeper
       → Lumberjack → Forester / Carpenter
       → Shepherd → Butcher / Leather Worker
       → Trapper → Hunter
```

**Best for:** Food production, resources, animal products

### KNOWLEDGE PATH
```
Worker → Teacher → Veteran Librarian → Guildmaster / Enchanter
       → Bard → Drummer / Singer / Guitarist
```

**Best for:** Enchanting, experience, entertainment

### SERVICE PATH
```
Worker → Barkeep → Innkeep → Landlord
       → Nurse → Doctor / Undertaker → Warlock
```

**Best for:** Hospitality, healing, dark arts

---

## Interlocking Dependencies

The mod forces you to develop MULTIPLE professions:

**Example: Engineer**
```
To craft: Engineer Hat
├── Needs: Blacksmith (for mechanical parts)
├── Needs: Mason (for stone frame)
└── Needs: Carpenter (for wood gears)
```

**Example: Mayor**
```
To craft: Zoning Guide
├── Needs: Manager (economic authority, from Merchant)
├── Needs: Mason (for civic buildings)
└── Needs: Carpenter (for bureaucracy furniture)
```

**Example: Captain of Guard**
```
To craft: Captain Badge
├── Needs: Knight (combat training, from Footman)
├── Needs: Blacksmith (weapon crafting)
└── Needs: Mason (bricks for badge)
```

---

## Villager Trades by Profession

### Blacksmith (Levels 1-3)
- Sells: Iron tools, weapons, shields
- Buys: Iron ingots, coal
- Advanced: Diamond gear, Brass Knuckles

### Carpenter (Levels 1-3)
- Sells: Chests, ladders, furniture
- Buys: Wood logs, planks
- Advanced: Carpenter Tools, Lutes

### Mason (Levels 1-3)
- Sells: Bricks, stone variants
- Buys: Stone, clay
- Advanced: Refined Bricks, Mason Station

### Merchant (Levels 1-3)
- Sells: Currency exchange (emeralds)
- Buys: Crops, goods
- Advanced: Trader Charter, Diplomat Seal

### Farmer (Levels 1-3)
- Sells: Bread, crops
- Buys: Seeds
- Advanced: Masterwork Hoe, Herbalist items

---

## Crafting Key Items

### Profession Token (Entry Point)
```
[I][E][I]
[E][P][E] = 1 Token
[I][E][I]
```

### Brass Ingot (Foundation Material)
```
Shapeless:
Copper + Copper + Gold Nugget = 2 Brass
```

### Tradesman Helmet (Combat Entry)
```
[L][ ][L]
[L][E][L] = Helmet
[L][L][L]
```
- L = Leather
- E = Emerald

### Zoning Guide (Mayor Advancement)
```
[B][B][B]
[G][D][G] = Zoning Guide
[P][P][P]
```
- B = Bricks
- G = Gold Ingot
- D = Diamond
- P = Parchment

### Anvil Hammer (Blacksmith Advancement)
```
[I][D][I]
[O][S][O] = Hammer
[ ][O][ ]
```
- I = Iron Block
- D = Diamond
- O = Oak Planks
- S = Stick

---

## Tips for Test Play

1. **Start Small:** Focus on 2-3 professions first
2. **Blacksmith First:** They make tools for everyone
3. **Trade Often:** Villagers need XP to level up
4. **Plan Ahead:** Look at what each profession unlocks
5. **Specialize:** Each player in multiplayer can focus on different paths

---

## Test Scenarios

### Scenario 1: Basic Village
- Start with 5 villagers
- Assign: 1 Merchant, 1 Blacksmith, 1 Carpenter, 1 Farmer, 1 Miner
- Trade between them to level up
- Advance to Level 3 and specialty paths

### Scenario 2: Military Outpost
- Start with Tradesman path
- Build up to Captain of Guard
- Test combat benefits

### Scenario 3: Economic Empire
- Focus on Merchant → Manager → Mayor chain
- Unlock all economic trades
- Build trade network

---

## Common Issues

**"Villager won't advance"**
- Check: Is villager Level 3?
- Check: Do you have the correct advancement item?
- Check: Is villager in the correct parent profession?

**"Can't craft item"**
- Check: Do you have the required profession unlocked?
- Check: Are dependencies met (other profession items)?

**"Villager trades are expensive"**
- Trade more to increase reputation
- Cure zombie villagers for discounts

---

## Commands (Creative/Debug)

```
/give @p villagecraft:profession_token
/give @p villagecraft:tradesman_helmet
/give @p villagecraft:zoning_guide
```

---

## Feedback for Testing

Document:
- Which professions feel balanced/unbalanced
- Crafting dependencies that feel too grindy
- Trades that are too cheap/expensive
- Missing QoL features
- Bugs or crashes

---

**Version:** 1.0.0-alpha
**Minecraft:** 1.20.1
**Fabric:** 0.15.7+
