# RedFox's Hat Trinket
RedFox's Hat Trinket is a mod that allows you to wear a hat as well as a face-accessory (in the form of carved pumpkins with custom item_model data) while still wearing a helmet.  
It accomplishes this by use of the [Trinkets Updated](https://modrinth.com/mod/elytra-trinket-updated) mod.

## Features
- Hats can be equipped in the `hat` slot.
- Face-accessories can be equipped in the `face` slot.
- When hats are equipped, the helmet will not be rendered (it will still behave like a normal helmet).
- When face-accessories are equipped, both the helmet and optional hat will be rendered along with the face-accessory.
- Hats and Face-accessories are Carved Pumpkins with custom item_model data (for an example of how to achieve this, check out [BC3_custom_hats](https://github.com/DieRednax/BC3_custom_hats))

## How to use and customize
### Customization by data-pack
To add a hat model to the list of allowed models for the face and hat slots, you will have to use a datapack:
1. Create an empty datapack with a `data/<namespace>` folder and a `pack.mcmeta` file (For more information, see the [Minecraft Wiki](https://minecraft.wiki/w/Tutorial:Creating_a_data_pack)).
2. Create `redfox-hat-trinket/slot_models/hat_models.json` for hats and `redfox-hat-trinket/slot_models/face_models.json` for face-accessories.
3. Both follow the same format:
```JSON
{
  "slot": "head/<face/hat>",
  "item_models": [
    
  ]
}
```
Inside `item_models`, you add a list of all item models (fully qualified with your resource pack's namespace) that are allowed for that slot.  

### How to get the items in minecraft
To get the items in minecraft, follow the following command:
```text
/give @s minecraft:carved_pumpkin[minecraft:item_model="<your item model>",trinkets:equipment={asset_id:"redfox-hat-trinket:head",equip_on_interact:true}]
```

## Compatibility
- **Minecraft:** `26.3+`
- **Mod loader:** Fabric
- **Dependencies:**
  - [Fabric API](https://modrinth.com/mod/fabric-api)
  - [Trinkets Updated](https://modrinth.com/mod/trinkets-updated)
- **Environment:** Required on both client and server

## Credits and Licensing
This mod is licenced under the MIT license.