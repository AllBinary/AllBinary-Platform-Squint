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
;; package org.allbinary.game.layer.geographic.map

(ns MiniMapLayer (:require-macros [JR]))

(JR/register 'MiniMapLayer 'AllBinaryLayer '[GeographicMapCellPositionEventListenerInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :allBinaryTiledLayer nil)
  (JR/fdefault this :geographicMapCellPositionFactory nil)
  (JR/fdefault this :list nil)
  (JR/fdefault this :basicColorList nil)
  (JR/fdefault this :positionList nil)
  (JR/fdefault this :animationInterface nil)
    (JR/fset this :lockObject (SynchObject/jnew_0))
  this)

    
(defn jinit_2 [this p_geographicMapInterface p_viewPosition]
  (let [ l_geographicMapInterface p_geographicMapInterface l_viewPosition p_viewPosition]
        (AllBinaryLayer/jinit_3 this (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING) (Rectangle/jnew_3 (JR/invoke (JR/scall 'PointFactory :jm_getInstance_0) :jm_createXY_2 0 (JR/invoke l_viewPosition :jm_getY_0)) (JR/invoke (JR/invoke l_geographicMapInterface :jm_getAllBinaryTiledLayer_0) :jm_getWidth_0) (JR/invoke (JR/invoke l_geographicMapInterface :jm_getAllBinaryTiledLayer_0) :jm_getHeight_0)) l_viewPosition) (jinitfields this)
        (JR/fset this :allBinaryTiledLayer (JR/invoke l_geographicMapInterface :jm_getAllBinaryTiledLayer_0))
        (JR/fset this :geographicMapCellPositionFactory (JR/invoke l_geographicMapInterface :jm_getGeographicMapCellPositionFactory_0))
        (JR/fset this :animationInterface (CircleFilledAnimation/jnew_3 (JR/invoke (JR/fget this :allBinaryTiledLayer) :jm_getCellWidth_0) (JR/invoke (JR/fget this :allBinaryTiledLayer) :jm_getCellHeight_0) (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :WHITE)))
        (JR/fset this :list (BasicArrayListD/jnew_0))
        (JR/fset this :basicColorList (BasicArrayListD/jnew_0))
        (JR/fset this :positionList (BasicArrayListD/jnew_0))
        (JR/invoke (JR/scall 'GeographicMapCellPositionEventHandler :jm_getInstance_0) :jm_addListener_1 this)
        (JR/invoke this :jm_init_0))
  this)

(defn jnew_2 [p_geographicMapInterface p_viewPosition ]
  (let [o (JR/alloc 'MiniMapLayer)] (jinit_2 o p_geographicMapInterface p_viewPosition) o))

    
(defn jm_init_0 [this]
  (let []
        (JR/invoke (JR/fget this :allBinaryTiledLayer) :jm_setPosition_3 (JR/fget this :x) (JR/fget this :y) (JR/fget this :z))))

    
(defn jm_onEvent_1 [this p_eventObject]
  (let [ l_eventObject p_eventObject]
        (JR/scall 'ForcedLogUtil :jm_log_2 (JR/fget (JR/scall 'EventStrings :jm_getInstance_0) :PERFORMANCE_MESSAGE) this)))
(JR/signature 'MiniMapLayer :jm_onEvent_1 "Lorg/allbinary/logic/util/event/AllBinaryEventObject;" 'jm_onEvent_1)

    
(defn jm_onRemoveGeographicMapCellPositionEvent_1 [this p_geographicMapCellPositionEvent]
  (let [ l_geographicMapCellPositionEvent p_geographicMapCellPositionEvent l_colorCompositeInterface (volatile! nil) l_index (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_colorCompositeInterface (JR/invoke l_geographicMapCellPositionEvent :jm_getSource_0))
            (vreset! l_index (JR/invoke (JR/fget this :list) :jm_indexOf_1 @l_colorCompositeInterface))
            (if (>= @l_index 0)
                (do
                (JR/invoke (JR/fget this :list) :jm_removeAt_1 @l_index)
                (JR/invoke (JR/fget this :basicColorList) :jm_removeAt_1 @l_index)
                (JR/invoke (JR/fget this :positionList) :jm_removeAt_1 @l_index))))))
(JR/signature 'MiniMapLayer :jm_onRemoveGeographicMapCellPositionEvent_1 "Lorg/allbinary/media/graphics/geography/map/event/GeographicMapCellPositionEvent;" 'jm_onRemoveGeographicMapCellPositionEvent_1)

    
(defn jm_onGeographicMapCellPositionEvent_1 [this p_geographicMapCellPositionEvent]
  (let [ l_geographicMapCellPositionEvent p_geographicMapCellPositionEvent l_colorCompositeInterface (volatile! nil) l_layerIndex (volatile! nil) l_size (volatile! nil) l_nextColorCompositeInterface (volatile! nil) l_index (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_point (volatile! nil) l_basicColor (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_colorCompositeInterface (JR/invoke l_geographicMapCellPositionEvent :jm_getSource_0))
            (vreset! l_layerIndex (int (JR/unchecked-negate (JR/c2i 1))))
            (vreset! l_size (JR/invoke (JR/fget this :list) :jm_size_0))
            (vreset! l_nextColorCompositeInterface nil)
            (do (vreset! l_index 0)
                (JR/jfor true false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_nextColorCompositeInterface (JR/invoke (JR/fget this :list) :jm_get_1 @l_index))
                (if (JR/eq @l_nextColorCompositeInterface @l_colorCompositeInterface)
                    (do
                    (vreset! l_layerIndex @l_index)
                    (JR/jbreak)))))
            (vreset! l_geographicMapCellPosition (JR/invoke (JR/fget this :geographicMapCellPositionFactory) :jm_getInstance_1 (JR/invoke l_geographicMapCellPositionEvent :jm_getGeographicMapCellPosition_0)))
            (vreset! l_point (JR/invoke @l_geographicMapCellPosition :jm_getPoint_0))
            (if (== @l_layerIndex (int (JR/unchecked-negate (JR/c2i 1))))
                (do
                (JR/invoke (JR/fget this :list) :jm_add_1 @l_colorCompositeInterface)
                (vreset! l_basicColor (JR/invoke @l_colorCompositeInterface :jm_getBasicColorP_0))
                (JR/invoke (JR/fget this :basicColorList) :jm_add_1 @l_basicColor)
                (JR/invoke (JR/fget this :positionList) :jm_add_1 @l_point)
                (vreset! l_layerIndex (int (JR/unchecked-subtract (JR/invoke (JR/fget this :basicColorList) :jm_size_0) 1))))
                (do
                (JR/invoke (JR/fget this :positionList) :jm_set_2 @l_layerIndex @l_point))))))
(JR/signature 'MiniMapLayer :jm_onGeographicMapCellPositionEvent_1 "Lorg/allbinary/media/graphics/geography/map/event/GeographicMapCellPositionEvent;" 'jm_onGeographicMapCellPositionEvent_1)

    
(defn jm_paintDots_1 [this p_graphics]
  (let [ l_graphics p_graphics l_localPositionList (volatile! nil) l_localBasicColorList (volatile! nil) l_length (volatile! nil) l_point (volatile! nil) l_basicColor (volatile! nil) l_index (volatile! nil)]
        (vreset! l_localPositionList (JR/fget this :positionList))
        (vreset! l_localBasicColorList (JR/fget this :basicColorList))
        (vreset! l_length (JR/invoke @l_localPositionList :jm_size_0))
        (vreset! l_point nil)
        (vreset! l_basicColor nil)
        (do (vreset! l_index @l_length)
            (JR/jfor false false (>= (JR/vinc l_index -1 :int false) 0) (do )
            (vreset! l_point (JR/invoke @l_localPositionList :jm_get_1 @l_index))
            (vreset! l_basicColor (JR/invoke @l_localBasicColorList :jm_get_1 @l_index))
            (JR/invoke l_graphics :jm_setColor_1 (JR/invoke @l_basicColor :jm_intValue_0))
            (JR/invoke (JR/fget this :animationInterface) :jm_setBasicColorP_1 @l_basicColor)
            (JR/invoke (JR/fget this :animationInterface) :jm_paintXY_3 l_graphics (JR/add (JR/invoke @l_point :jm_getX_0) (JR/fget this :x)) (JR/add (JR/invoke @l_point :jm_getY_0) (JR/fget this :y)))))))
(JR/signature 'MiniMapLayer :jm_paintDots_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paintDots_1)

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics p_graphics]
        (JR/invoke (JR/fget this :allBinaryTiledLayer) :jm_paint_1 l_graphics)
        (JR/invoke this :jm_paintDots_1 l_graphics)))
(JR/signature 'MiniMapLayer :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)



