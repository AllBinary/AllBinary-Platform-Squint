;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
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
;; package org.allbinary.game.input

(ns ScrollMapPlayerGameInput (:require-macros [JR]))

(JR/register 'ScrollMapPlayerGameInput 'PlayerGameInput '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :inputProcessorArray nil)
  (JR/fdefault this :border 0)
  (JR/fdefault this :inputList nil)
  (JR/fdefault this :isSingleKeyProcessing false)
  (JR/fdefault this :geographicMapInterface nil)
  (JR/fdefault this :maxBottom 0)
  (JR/fdefault this :maxRight 0)
  (JR/fdefault this :scrollMapEvent nil)
    (JR/fset this :inputProcessorArray (JR/anew "Object" 1 (JR/fget (JR/scall 'InputFactory :jm_getInstance_0) :MAX)))
    (JR/fset this :border 150)
    (JR/fset this :isSingleKeyProcessing (or (JR/invoke (JR/scall 'Features :jm_getInstance_0) :jm_isFeature_1 (JR/fget (JR/scall 'InputFeatureFactory :jm_getInstance_0) :SINGLE_KEY_REPEAT_PRESS)) (JR/invoke (JR/scall 'Features :jm_getInstance_0) :jm_isFeature_1 (JR/fget (JR/scall 'InputFeatureFactory :jm_getInstance_0) :SINGLE_KEY_PRESS))))
    (JR/fset this :scrollMapEvent (ScrollMapEvent/jnew_1 this))
  this)

    
(defn jinit_3 [this p_geographicMapInterface p_list p_playerInputId]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_list (volatile! p_list) l_playerInputId (volatile! p_playerInputId)]
        (PlayerGameInput/jinit_3 this @l_list (BasicArrayListD/jnew_0) @l_playerInputId) (jinitfields this)
        (JR/invoke this :jm_initInputProcessors_0)
        (JR/fset this :geographicMapInterface @l_geographicMapInterface)
        (JR/fset this :inputList @l_list)
        (JR/invoke this :jm_init_0))
  this)

(defn jnew_3 [p_geographicMapInterface p_list p_playerInputId ]
  (let [o (JR/alloc 'ScrollMapPlayerGameInput)] (jinit_3 o p_geographicMapInterface p_list p_playerInputId) o))

    
(defn jm_move_2 [this p_dx p_dy]
  (let [ l_dx (volatile! p_dx) l_dy (volatile! p_dy) l_terrainTiledLayer (volatile! nil)]
        (vreset! l_terrainTiledLayer (JR/invoke (JR/fget this :geographicMapInterface) :jm_getAllBinaryTiledLayer_0))
        (JR/invoke @l_terrainTiledLayer :jm_moveDXY_2 (int (JR/unchecked-negate (JR/c2i @l_dx))) (int (JR/unchecked-negate (JR/c2i @l_dy))))
        (JR/invoke (JR/fget this :scrollMapEvent) :jm_setDxDy_2 (int (JR/unchecked-negate (JR/c2i @l_dx))) (int (JR/unchecked-negate (JR/c2i @l_dy))))
        (JR/invoke (JR/scall 'ScrollMapEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :scrollMapEvent))))
(JR/signature 'ScrollMapPlayerGameInput :jm_move_2 "II" 'jm_move_2)

    
(defn jm_init_0 [this]
  (let []
        (JR/fset this :maxBottom (JR/invoke this :jm_getSpecialHeight_0))
        (JR/fset this :maxRight (JR/invoke this :jm_getSpecialWidth_0))))

    
(defn jm_scrollMiddleX_0 [this]
  (let [ l_terrainTiledLayer (volatile! nil) l_displayInfo (volatile! nil) l_diffX (volatile! nil)]
        (vreset! l_terrainTiledLayer (JR/invoke (JR/fget this :geographicMapInterface) :jm_getAllBinaryTiledLayer_0))
        (vreset! l_displayInfo (JR/scall 'DisplayInfoSingleton :jm_getInstance_0))
        (JR/invoke this :jm_move_2 (int (JR/unchecked-negate (JR/c2i (JR/invoke @l_terrainTiledLayer :jm_getXP_0)))) 0)
        (if (< (JR/invoke @l_terrainTiledLayer :jm_getWidth_0) (JR/invoke @l_displayInfo :jm_getLastWidth_0))
            (do
            (vreset! l_diffX (JR/ishr (int (JR/unchecked-subtract (JR/invoke @l_displayInfo :jm_getLastWidth_0) (JR/invoke @l_terrainTiledLayer :jm_getWidth_0))) 1))
            (JR/invoke this :jm_move_2 (int (JR/unchecked-negate (JR/c2i @l_diffX))) 0))
            (do
            (vreset! l_diffX (JR/ishr (int (JR/unchecked-subtract (JR/invoke @l_terrainTiledLayer :jm_getWidth_0) (JR/invoke @l_displayInfo :jm_getLastWidth_0))) 1))
            (JR/invoke this :jm_move_2 @l_diffX 0)))))

    
(defn jm_scrollY_1 [this p_anchor]
  (let [ l_anchor (volatile! p_anchor) l_terrainTiledLayer (volatile! nil) l_displayInfo (volatile! nil) l_diffY (volatile! nil)]
        (vreset! l_terrainTiledLayer (JR/invoke (JR/fget this :geographicMapInterface) :jm_getAllBinaryTiledLayer_0))
        (vreset! l_displayInfo (JR/scall 'DisplayInfoSingleton :jm_getInstance_0))
        (if (== @l_anchor (JR/sget 'Graphics "TOP"))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Top" this "scrollY"))
            (if (== @l_anchor (JR/sget 'Graphics "BOTTOM"))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Bottom" this "scrollY")
            (vreset! l_diffY (int (JR/unchecked-subtract (JR/invoke @l_terrainTiledLayer :jm_getHeight_0) (JR/invoke @l_displayInfo :jm_getLastHeight_0))))
            (JR/invoke this :jm_move_2 0 @l_diffY))
            (if (== @l_anchor (JR/sget 'Graphics "VCENTER"))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Center" this "scrollY")
            (vreset! l_diffY (JR/idiv (int (JR/unchecked-subtract (JR/invoke @l_terrainTiledLayer :jm_getHeight_0) (JR/invoke @l_displayInfo :jm_getLastHeight_0))) 2))
            (JR/invoke this :jm_move_2 0 @l_diffY))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "No Such Anchor Supported"))))))))
(JR/signature 'ScrollMapPlayerGameInput :jm_scrollY_1 "I" 'jm_scrollY_1)

    
(defn jm_up_0 [this]
  (let [ l_y (volatile! nil)]
        (vreset! l_y (int (JR/unchecked-subtract (JR/invoke (JR/invoke (JR/fget this :geographicMapInterface) :jm_getAllBinaryTiledLayer_0) :jm_getYP_0) 10)))
        (if (JR/invoke this :jm_keepOnMapMinY_1 @l_y)
            (do
            (JR/invoke this :jm_move_2 0 (int (JR/unchecked-negate (JR/c2i 10))))))))

    
(defn jm_down_0 [this]
  (let [ l_y (volatile! nil)]
        (vreset! l_y (int (JR/unchecked-add (int (JR/unchecked-negate (JR/c2i (JR/invoke (JR/invoke (JR/fget this :geographicMapInterface) :jm_getAllBinaryTiledLayer_0) :jm_getYP_0)))) 10)))
        (if (JR/invoke this :jm_keepOnMapMaxY_1 @l_y)
            (do
            (JR/invoke this :jm_move_2 0 10)))))

    
(defn jm_right_0 [this]
  (let [ l_x (volatile! nil)]
        (vreset! l_x (int (JR/unchecked-add (JR/invoke (JR/invoke (JR/fget this :geographicMapInterface) :jm_getAllBinaryTiledLayer_0) :jm_getYP_0) 10)))
        (if (JR/invoke this :jm_keepOnMapMinX_1 @l_x)
            (do
            (JR/invoke this :jm_move_2 10 0)))))

    
(defn jm_left_0 [this]
  (let [ l_x (volatile! nil)]
        (vreset! l_x (int (JR/unchecked-subtract (int (JR/unchecked-negate (JR/c2i (JR/invoke (JR/invoke (JR/fget this :geographicMapInterface) :jm_getAllBinaryTiledLayer_0) :jm_getYP_0)))) 10)))
        (if (JR/invoke this :jm_keepOnMapMaxX_1 @l_x)
            (do
            (JR/invoke this :jm_move_2 (int (JR/unchecked-negate (JR/c2i 10))) 0)))))

    
(defn jm_initInputProcessors_0 [this]
  (let []
        (JR/aset* (JR/fget this :inputProcessorArray) (JR/sget 'Canvas "UP") (ScrollMapUpGameInputProcessor/jnew_1 this))
        (JR/aset* (JR/fget this :inputProcessorArray) (JR/sget 'Canvas "DOWN") (ScrollMapDownGameInputProcessor/jnew_1 this))
        (JR/aset* (JR/fget this :inputProcessorArray) (JR/sget 'Canvas "KEY_NUM9") (ScrollMapRightGameInputProcessor/jnew_1 this))
        (JR/aset* (JR/fget this :inputProcessorArray) (JR/sget 'Canvas "KEY_NUM7") (ScrollMapLeftGameInputProcessor/jnew_1 this))
        (JR/scall 'GameInputProcessorUtil :jm_init_1 (JR/fget this :inputProcessorArray))))

    
(defn jm_processInputKey_1 [this p_key]
  (let [ l_key (volatile! p_key)]
        (JR/invoke (JR/aget* (JR/fget this :inputProcessorArray) @l_key) :jm_processEvent_2 (JR/scall 'AllBinaryGameLayerManager :jm_getNullInstance_0) (JR/sget 'GameKeyEvent "NONE"))))
(JR/signature 'ScrollMapPlayerGameInput :jm_processInputKey_1 "I" 'jm_processInputKey_1)

    
(defn jm_processInput_1 [this p_layerManager]
  (let [ l_layerManager (volatile! p_layerManager) l_size (volatile! nil) l_key (volatile! nil) l_gameKeyEvent (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_size (JR/invoke (JR/fget this :inputList) :jm_size_0))
            (vreset! l_key 0)
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_gameKeyEvent (JR/invoke (JR/fget this :inputList) :jm_get_1 @l_index))
                (vreset! l_key (JR/invoke @l_gameKeyEvent :jm_getKey_0))
                (JR/invoke this :jm_processInputKey_1 @l_key)))
            (if (JR/fget this :isSingleKeyProcessing)
                (do
                (JR/invoke this :jm_clear_0))
                (do
                (JR/invoke this :jm_update_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :gameInputStrings) :PROCESS_INPUT) @l_e)) :else (throw jt)))))))
(JR/signature 'ScrollMapPlayerGameInput :jm_processInput_1 "Lorg/allbinary/layer/AllBinaryLayerManager;" 'jm_processInput_1)

    
(defn jm_getSpecialHeight_0 [this]
  (let [ l_terrainTiledLayer (volatile! nil) l_displayInfo (volatile! nil)]
        (vreset! l_terrainTiledLayer (JR/invoke (JR/fget this :geographicMapInterface) :jm_getAllBinaryTiledLayer_0))
        (vreset! l_displayInfo (JR/scall 'DisplayInfoSingleton :jm_getInstance_0))
        (if (> (JR/invoke @l_terrainTiledLayer :jm_getHeight_0) (JR/invoke @l_displayInfo :jm_getLastHeight_0))
            (do
            (int (JR/unchecked-subtract (JR/invoke @l_terrainTiledLayer :jm_getHeight_0) (JR/invoke @l_displayInfo :jm_getLastHeight_0))))
            (do
            (int (JR/unchecked-add (int (JR/unchecked-subtract (JR/invoke @l_displayInfo :jm_getLastHeight_0) (JR/invoke @l_terrainTiledLayer :jm_getHeight_0))) (JR/invoke @l_terrainTiledLayer :jm_getCellHeight_0)))))))

    
(defn jm_getSpecialWidth_0 [this]
  (let [ l_terrainTiledLayer (volatile! nil) l_displayInfo (volatile! nil)]
        (vreset! l_terrainTiledLayer (JR/invoke (JR/fget this :geographicMapInterface) :jm_getAllBinaryTiledLayer_0))
        (vreset! l_displayInfo (JR/scall 'DisplayInfoSingleton :jm_getInstance_0))
        (if (> (JR/invoke @l_terrainTiledLayer :jm_getWidth_0) (JR/invoke @l_displayInfo :jm_getLastWidth_0))
            (do
            (int (JR/unchecked-subtract (JR/invoke @l_terrainTiledLayer :jm_getWidth_0) (JR/invoke @l_displayInfo :jm_getLastWidth_0))))
            (do
            (int (JR/unchecked-add (int (JR/unchecked-subtract (JR/invoke @l_displayInfo :jm_getLastWidth_0) (JR/invoke @l_terrainTiledLayer :jm_getWidth_0))) (JR/invoke @l_terrainTiledLayer :jm_getCellWidth_0)))))))

    
(defn jm_keepOnMapMaxY_1 [this p_newY]
  (let [ l_newY (volatile! p_newY) l_y (volatile! nil)]
        (vreset! l_y (JR/invoke (JR/invoke (JR/fget this :geographicMapInterface) :jm_getAllBinaryTiledLayer_0) :jm_getYP_0))
        (if (> @l_y (int (JR/unchecked-add (JR/fget this :maxBottom) (JR/fget this :border))))
            (do
            false)
            (do
            true))))
(JR/signature 'ScrollMapPlayerGameInput :jm_keepOnMapMaxY_1 "I" 'jm_keepOnMapMaxY_1)

    
(defn jm_keepOnMapMinY_1 [this p_newY]
  (let [ l_newY (volatile! p_newY) l_y (volatile! nil)]
        (vreset! l_y (JR/invoke (JR/invoke (JR/fget this :geographicMapInterface) :jm_getAllBinaryTiledLayer_0) :jm_getYP_0))
        (if (< @l_y (int (JR/unchecked-negate (JR/c2i (JR/fget this :border)))))
            (do
            false)
            (do
            true))))
(JR/signature 'ScrollMapPlayerGameInput :jm_keepOnMapMinY_1 "I" 'jm_keepOnMapMinY_1)

    
(defn jm_keepOnMapMaxX_1 [this p_newX]
  (let [ l_newX (volatile! p_newX) l_x (volatile! nil)]
        (vreset! l_x (JR/invoke (JR/invoke (JR/fget this :geographicMapInterface) :jm_getAllBinaryTiledLayer_0) :jm_getXP_0))
        (if (< @l_x (int (JR/unchecked-subtract (int (JR/unchecked-negate (JR/c2i (JR/fget this :maxRight)))) (JR/fget this :border))))
            (do
            false)
            (do
            true))))
(JR/signature 'ScrollMapPlayerGameInput :jm_keepOnMapMaxX_1 "I" 'jm_keepOnMapMaxX_1)

    
(defn jm_keepOnMapMinX_1 [this p_newX]
  (let [ l_newX (volatile! p_newX) l_x (volatile! nil)]
        (vreset! l_x (JR/invoke (JR/invoke (JR/fget this :geographicMapInterface) :jm_getAllBinaryTiledLayer_0) :jm_getXP_0))
        (if (> @l_x (JR/fget this :border))
            (do
            false)
            (do
            true))))
(JR/signature 'ScrollMapPlayerGameInput :jm_keepOnMapMinX_1 "I" 'jm_keepOnMapMinX_1)



