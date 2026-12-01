;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2006 AllBinary 
;;  
;; By agreeing to this license you and any business entity you represent are 
;; legally bound to the AllBinary Open License Version 1 legal agreement. 
;;  
;; You may obtain the AllBinary Open License Version 1 legal agreement from 
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
;;  
;; Created By: Travis Berthelot 
;;   
;; Generated Code Do Not Modify
;; package org.allbinary.game.layer.unit

(ns UnitItemArrayFactory (:require-macros [JR]))

(JR/register 'UnitItemArrayFactory nil '[ItemArraySingletonFactoryInterface])

(def jsv_ITEMS (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_ITEMS [] (JR/ensure-init jclinit-state jclinit) @jsv_ITEMS)
(defn jstatic_set_ITEMS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ITEMS v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_ITEMS (JR/fget (JR/scall 'CustomItemUtil :jm_getInstance_0) :CUSTOM_ITEM_ARRAY))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :commonSeps nil)
  (JR/fdefault this :basicColor nil)
  (JR/fdefault this :resources nil)
    (JR/fset this :commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
    (JR/fset this :basicColor (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :WHITE))
  this)

    
(defn jinit_1 [this p_resources]
  (let [ l_resources (volatile! p_resources)]
    nil (jinitfields this)
        (JR/fset this :resources @l_resources))
  this)

(defn jnew_1 [p_resources ]
  (let [o (JR/alloc 'UnitItemArrayFactory)] (jinit_1 o p_resources) o))

    
(defn jm_createFlagItem_2 [this p_flagResources p_layerInterfaceFactoryInterface]
  (let [ l_flagResources (volatile! p_flagResources) l_layerInterfaceFactoryInterface (volatile! p_layerInterfaceFactoryInterface) l_name (volatile! nil) l_index (volatile! nil)]
        (vreset! l_name (JR/fget @l_flagResources :NAME))
        (vreset! l_index (JR/invoke @l_name :jm_indexOf_1 (JR/fget (JR/fget this :commonSeps) :SPACE)))
        (if (>= @l_index 0)
            (do
            (vreset! l_name (JR/invoke @l_name :jm_substring_1 @l_index))))
        (JR/invoke this :jm_createNamedFlagItem_3 @l_flagResources @l_name @l_layerInterfaceFactoryInterface)))
(JR/signature 'UnitItemArrayFactory :jm_createFlagItem_2 "Lorg/allbinary/game/layer/waypoint/FlagGameResources;Lorg/allbinary/layer/LayerInterfaceFactoryInterface;" 'jm_createFlagItem_2)

    
(defn jm_createNamedFlagItem_3 [this p_flagResources p_name p_layerInterfaceFactoryInterface]
  (let [ l_flagResources (volatile! p_flagResources) l_name (volatile! p_name) l_layerInterfaceFactoryInterface (volatile! p_layerInterfaceFactoryInterface) l_IMAGE_CACHE (volatile! nil) l_image (volatile! nil) l_item (volatile! nil)]
        (vreset! l_IMAGE_CACHE (JR/scall 'GameFeatureImageCacheFactory :jm_getInstance_0))
        (vreset! l_image (JR/invoke @l_IMAGE_CACHE :jm_getWithKey_1 (JR/fget @l_flagResources :RESOURCE_ICON)))
        (vreset! l_item (LayerInterfaceFactoryImageItem/jnew_7 @l_name @l_image (JR/sget 'ImageItem "LAYOUT_DEFAULT") (JR/fget @l_flagResources :NAME) (JR/fget this :basicColor) (JR/afrom "Object" 1 [(RTSLayerTextAnimation/jnew_2 (JR/fget (JR/scall 'RTSGameStrings :jm_getInstance_0) :DRAGGABLE) @l_image)]) @l_layerInterfaceFactoryInterface))
        @l_item))
(JR/signature 'UnitItemArrayFactory :jm_createNamedFlagItem_3 "Lorg/allbinary/game/layer/waypoint/FlagGameResources;Ljava/lang/String;Lorg/allbinary/layer/LayerInterfaceFactoryInterface;" 'jm_createNamedFlagItem_3)

    
(defn jm_getItems_0 [this]
  (let []
        (UnitItemArrayFactory/jstatic_ITEMS)))

    
(defn jm_getResources_0 [this]
  (let []
        (JR/fget this :resources)))

    
(defn jm_indexOf_1 [this p_basicGameResources]
  (let [ l_basicGameResources (volatile! p_basicGameResources) l_index (volatile! nil)](JR/method
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/alen (JR/fget this :resources)) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (if (JR/eq (JR/aget* (JR/fget this :resources) @l_index) @l_basicGameResources)
                (do
                (JR/jreturn @l_index)))))
        (int (JR/unchecked-negate (JR/c2i 1))))))
(JR/signature 'UnitItemArrayFactory :jm_indexOf_1 "Lorg/allbinary/game/layer/resources/BasicGameResources;" 'jm_indexOf_1)



