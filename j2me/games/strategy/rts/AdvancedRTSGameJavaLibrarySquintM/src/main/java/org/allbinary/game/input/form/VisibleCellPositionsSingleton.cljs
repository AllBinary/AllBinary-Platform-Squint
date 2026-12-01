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
;; package org.allbinary.game.input.form

(ns VisibleCellPositionsSingleton (:require-macros [JR]))

(JR/register 'VisibleCellPositionsSingleton nil '[BuildingEventListenerInterface ScrollMapEventListenerInterface])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (VisibleCellPositionsSingleton/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :stationaryVisibleCellPositions nil)
  (JR/fdefault this :visibleCellPositions nil)
  (JR/fdefault this :currentlyVisibleCellPositions nil)
  (JR/fdefault this :ALL_VISIBLE_TILEDLAYER nil)
  (JR/fdefault this :simpleTiledLayer nil)
  (JR/fdefault this :paintSimpleTiledLayer nil)
  (JR/fdefault this :currentIndex 0)
    (JR/fset this :stationaryVisibleCellPositions (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_SHORT_ARRAY_ARRAY))
    (JR/fset this :visibleCellPositions (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_SHORT_ARRAY_ARRAY))
    (JR/fset this :currentlyVisibleCellPositions (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_SHORT_ARRAY_ARRAY))
    (JR/fset this :ALL_VISIBLE_TILEDLAYER (SimpleTiledLayer/jnew_4 0 0 0 0))
    (JR/fset this :simpleTiledLayer (JR/fget this :ALL_VISIBLE_TILEDLAYER))
    (JR/fset this :paintSimpleTiledLayer (JR/fget this :ALL_VISIBLE_TILEDLAYER))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (VisibleCellPositionsSingleton/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/invoke (JR/scall 'LocalPlayerBuildingEventHandler :jm_getInstance_0) :jm_addListenerInterface_1 this)
        (JR/invoke (JR/scall 'ScrollMapEventHandler :jm_getInstance_0) :jm_addListenerInterface_1 this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'VisibleCellPositionsSingleton)] (jinit_0 o) o))

    
(defn jm_init_1 [this p_simpleTiledLayer]
  (let [ l_simpleTiledLayer (volatile! p_simpleTiledLayer) l_rows (volatile! nil) l_columns (volatile! nil)]
        (JR/fset this :paintSimpleTiledLayer (JR/fget this :ALL_VISIBLE_TILEDLAYER))
        (JR/fset this :currentIndex 0)
        (vreset! l_rows (JR/invoke @l_simpleTiledLayer :jm_getRows_0))
        (vreset! l_columns (JR/invoke @l_simpleTiledLayer :jm_getColumns_0))
        (JR/fset this :stationaryVisibleCellPositions (JR/anew "SHORT" 2 @l_rows @l_columns))
        (JR/fset this :visibleCellPositions (JR/anew "SHORT" 2 @l_rows @l_columns))
        (JR/fset this :currentlyVisibleCellPositions (JR/anew "SHORT" 2 @l_rows @l_columns))
        (JR/invoke this :jm_setSimpleTiledLayer_1 @l_simpleTiledLayer)))
(JR/signature 'VisibleCellPositionsSingleton :jm_init_1 "Ljavax/microedition/lcdui/game/SimpleTiledLayer;" 'jm_init_1)

    
(defn jm_onEvent_1 [this p_eventObject]
  (let [ l_eventObject (volatile! p_eventObject)]
        (JR/scall 'ForcedLogUtil :jm_log_2 (JR/fget (JR/scall 'EventStrings :jm_getInstance_0) :PERFORMANCE_MESSAGE) this)))
(JR/signature 'VisibleCellPositionsSingleton :jm_onEvent_1 "Lorg/allbinary/logic/util/event/AllBinaryEventObject;" 'jm_onEvent_1)

    
(defn jm_onBuildingEvent_1 [this p_event]
  (let [ l_event (volatile! p_event)]
        (JR/fset this :paintSimpleTiledLayer (JR/fget this :simpleTiledLayer))))
(JR/signature 'VisibleCellPositionsSingleton :jm_onBuildingEvent_1 "Lorg/allbinary/game/layer/RTSLayerEvent;" 'jm_onBuildingEvent_1)

    
(defn jm_onMoveEvent_1 [this p_scrollMapEvent]
  (let [ l_scrollMapEvent (volatile! p_scrollMapEvent)]
        (JR/invoke this :jm_move_2 (JR/invoke @l_scrollMapEvent :jm_getDx_0) (JR/invoke @l_scrollMapEvent :jm_getDy_0))))
(JR/signature 'VisibleCellPositionsSingleton :jm_onMoveEvent_1 "Lorg/allbinary/layer/event/ScrollMapEvent;" 'jm_onMoveEvent_1)

    
(defn jm_addStationaryCellPositions_1 [this p_list]
  (let [ l_list (volatile! p_list) l_cellPosition (volatile! nil) l_index (volatile! nil)]
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke @l_list :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_cellPosition (JR/invoke @l_list :jm_get_1 @l_index))
            (JR/ainc (JR/aget* (JR/fget this :stationaryVisibleCellPositions) (JR/invoke @l_cellPosition :jm_getRow_0)) (JR/invoke @l_cellPosition :jm_getColumn_0) 1 :any false)))))
(JR/signature 'VisibleCellPositionsSingleton :jm_addStationaryCellPositions_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_addStationaryCellPositions_1)

    
(defn jm_removeStationaryCellPositions_1 [this p_list]
  (let [ l_list (volatile! p_list) l_cellPosition (volatile! nil) l_index (volatile! nil)]
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke @l_list :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_cellPosition (JR/invoke @l_list :jm_get_1 @l_index))
            (JR/ainc (JR/aget* (JR/fget this :stationaryVisibleCellPositions) (JR/invoke @l_cellPosition :jm_getRow_0)) (JR/invoke @l_cellPosition :jm_getColumn_0) -1 :any false)))))
(JR/signature 'VisibleCellPositionsSingleton :jm_removeStationaryCellPositions_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_removeStationaryCellPositions_1)

    
(defn jm_update_0 [this]
  (let [ l_temp (volatile! nil) l_index2 (volatile! nil) l_index (volatile! nil)]
        (if (== (JR/fget this :currentIndex) 0)
            (do
            (vreset! l_temp (JR/fget this :currentlyVisibleCellPositions))
            (JR/fset this :currentlyVisibleCellPositions (JR/fget this :visibleCellPositions))
            (JR/fset this :visibleCellPositions @l_temp)
            (do (vreset! l_index (int (JR/unchecked-subtract (JR/alen (JR/fget this :visibleCellPositions)) 1)))
                (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
                (do (vreset! l_index2 (int (JR/unchecked-subtract (JR/alen (JR/aget* (JR/fget this :visibleCellPositions) 0)) 1)))
                    (JR/jfor false false (>= @l_index2 0) (do (JR/vinc l_index2 -1 :int false))
                    (JR/aset* (JR/aget* (JR/fget this :visibleCellPositions) @l_index) @l_index2 (JR/aget* (JR/aget* (JR/fget this :stationaryVisibleCellPositions) @l_index) @l_index2))))))))
        (JR/finc this :currentIndex 1 :int false)
        (if (> (JR/fget this :currentIndex) 10)
            (do
            (JR/fset this :currentIndex 0)))))

    
(defn jm_shouldProcess_0 [this]
  (let []
        (if (== (JR/fget this :currentIndex) 0)
            (do
            true)
            (do
            false))))

    
(defn jm_addCellPositions_1 [this p_list]
  (let [ l_list (volatile! p_list) l_cellPosition (volatile! nil) l_index (volatile! nil)]
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke @l_list :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_cellPosition (JR/invoke @l_list :jm_get_1 @l_index))
            (JR/ainc (JR/aget* (JR/fget this :visibleCellPositions) (JR/invoke @l_cellPosition :jm_getRow_0)) (JR/invoke @l_cellPosition :jm_getColumn_0) 1 :any false)))))
(JR/signature 'VisibleCellPositionsSingleton :jm_addCellPositions_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_addCellPositions_1)

    
(defn jm_isVisible_1 [this p_cellPosition]
  (let [ l_cellPosition (volatile! p_cellPosition)]
        (if (> (JR/aget* (JR/aget* (JR/fget this :visibleCellPositions) (JR/invoke @l_cellPosition :jm_getRow_0)) (JR/invoke @l_cellPosition :jm_getColumn_0)) 0)
            (do
            true)
            (do
            false))))
(JR/signature 'VisibleCellPositionsSingleton :jm_isVisible_1 "Lorg/allbinary/graphics/CellPosition;" 'jm_isVisible_1)

    
(defn jm_move_2 [this p_dx p_dy]
  (let [ l_dx (volatile! p_dx) l_dy (volatile! p_dy)]
        (JR/invoke (JR/invoke this :jm_getSimpleTiledLayer_0) :jm_moveDXY_2 @l_dx @l_dy)))
(JR/signature 'VisibleCellPositionsSingleton :jm_move_2 "II" 'jm_move_2)

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        (JR/invoke (JR/fget this :paintSimpleTiledLayer) :jm_paint_2 @l_graphics (JR/fget this :currentlyVisibleCellPositions))))
(JR/signature 'VisibleCellPositionsSingleton :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_setSimpleTiledLayer_1 [this p_simpleTiledLayer]
  (let [ l_simpleTiledLayer (volatile! p_simpleTiledLayer)]
        (JR/fset this :simpleTiledLayer @l_simpleTiledLayer)))
(JR/signature 'VisibleCellPositionsSingleton :jm_setSimpleTiledLayer_1 "Ljavax/microedition/lcdui/game/SimpleTiledLayer;" 'jm_setSimpleTiledLayer_1)

    
(defn jm_getSimpleTiledLayer_0 [this]
  (let []
        (JR/fget this :simpleTiledLayer)))



