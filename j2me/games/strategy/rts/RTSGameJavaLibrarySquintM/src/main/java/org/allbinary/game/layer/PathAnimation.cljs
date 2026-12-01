;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2003 AllBinary 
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
;; package org.allbinary.game.layer

(ns PathAnimation (:require-macros [JR]))

(JR/register 'PathAnimation 'Animation '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :linePathAnimation nil)
  (JR/fdefault this :pathFindingLayer nil)
  (JR/fdefault this :allBinaryGameLayerManagerP nil)
  (JR/fdefault this :startColor nil)
  (JR/fdefault this :middleColor nil)
  (JR/fdefault this :endColor nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :allBinaryGameLayerManagerP (JR/scall 'AllBinaryGameLayerManager :jm_getNullInstance_0))
    (JR/fset this :startColor (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :RED))
    (JR/fset this :middleColor (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :BLUE))
    (JR/fset this :endColor (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :GREEN))
  this)

    
(defn jinit_2 [this p_pathFindingLayer p_linePathAnimation]
  (let [ l_pathFindingLayer (volatile! p_pathFindingLayer) l_linePathAnimation (volatile! p_linePathAnimation)]
    (Animation/jinit_0 this) (jinitfields this)
        (JR/fset this :pathFindingLayer @l_pathFindingLayer)
        (JR/fset this :linePathAnimation @l_linePathAnimation))
  this)

(defn jnew_2 [p_pathFindingLayer p_linePathAnimation ]
  (let [o (JR/alloc 'PathAnimation)] (jinit_2 o p_pathFindingLayer p_linePathAnimation) o))

    
(defn jm_setAllBinaryGameLayerManager_1 [this p_allBinaryGameLayerManager]
  (let [ l_allBinaryGameLayerManager (volatile! p_allBinaryGameLayerManager)]
        (JR/fset this :allBinaryGameLayerManagerP @l_allBinaryGameLayerManager)))
(JR/signature 'PathAnimation :jm_setAllBinaryGameLayerManager_1 "Lorg/allbinary/game/layer/AllBinaryGameLayerManager;" 'jm_setAllBinaryGameLayerManager_1)

    
(defn jm_nextFrame_0 [this]
  (let []
        nil))

    
(defn jm_paintXY_3 [this p_graphics p_x p_y]
  (let [ l_graphics (volatile! p_graphics) l_x (volatile! p_x) l_y (volatile! p_y) l_waypointBehaviorBase (volatile! nil) l_geographicMapCellHistory (volatile! nil) l_list (volatile! nil) l_size (volatile! nil) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil) l_tiledLayer (volatile! nil) l_geographicMapCellPosition (volatile! nil) l_nextPoint (volatile! nil) l_point (volatile! nil) l_start (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_waypointBehaviorBase (JR/invoke (JR/fget this :pathFindingLayer) :jm_getWaypointBehavior_0))
            (if (some? @l_waypointBehaviorBase)
                (do
                (vreset! l_geographicMapCellHistory (JR/invoke @l_waypointBehaviorBase :jm_getCurrentGeographicMapCellHistory_0))
                (vreset! l_list (JR/invoke @l_geographicMapCellHistory :jm_getTracked_0))
                (vreset! l_size (JR/invoke @l_list :jm_size_0))
                (if (> @l_size 0)
                    (do
                    (vreset! l_geographicMapCompositeInterface (JR/fget this :allBinaryGameLayerManagerP))
                    (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
                    (vreset! l_tiledLayer (JR/invoke @l_geographicMapInterface :jm_getAllBinaryTiledLayer_0))
                    (vreset! l_geographicMapCellPosition (JR/sget 'SimpleGeographicMapCellPositionFactory "NULL_GEOGRAPHIC_MAP_CELL_POSITION"))
                    (vreset! l_nextPoint nil)
                    (vreset! l_point nil)
                    (vreset! l_start (int (JR/unchecked-subtract @l_size 2)))
                    (do (vreset! l_index 0)
                        (JR/jfor false false (< @l_index (int (JR/unchecked-subtract @l_size 1))) (do (JR/vinc l_index 1 :int false))
                        (if (== @l_index @l_start)
                            (do
                            (JR/invoke this :jm_setBasicColorP_1 (JR/fget this :startColor))
                            (JR/invoke (JR/fget this :basicSetColorUtil) :jm_setBasicColorP3_3 @l_graphics (JR/invoke this :jm_getBasicColorP_0) (JR/invoke this :jm_getColor_0)))
                            (if (JR/invoke @l_geographicMapCellHistory :jm_isVisited_1 @l_geographicMapCellPosition)
                            (do
                            (JR/invoke this :jm_setBasicColorP_1 (JR/fget this :endColor))
                            (JR/invoke (JR/fget this :basicSetColorUtil) :jm_setBasicColorP3_3 @l_graphics (JR/invoke this :jm_getBasicColorP_0) (JR/invoke this :jm_getColor_0)))
                            (do
                            (JR/invoke this :jm_setBasicColorP_1 (JR/fget this :middleColor))
                            (JR/invoke (JR/fget this :basicSetColorUtil) :jm_setBasicColorP3_3 @l_graphics (JR/invoke this :jm_getBasicColorP_0) (JR/invoke this :jm_getColor_0)))))
                        (vreset! l_geographicMapCellPosition (JR/invoke @l_list :jm_get_1 @l_index))
                        (vreset! l_point (JR/invoke @l_geographicMapCellPosition :jm_getMidPoint_0))
                        (vreset! l_geographicMapCellPosition (JR/invoke @l_list :jm_get_1 (int (JR/unchecked-add @l_index 1))))
                        (vreset! l_nextPoint (JR/invoke @l_geographicMapCellPosition :jm_getMidPoint_0))
                        (JR/invoke (JR/fget this :linePathAnimation) :jm_paint_4 @l_graphics @l_point @l_nextPoint @l_tiledLayer))))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Cleared Target" this (JR/fget (JR/scall 'CanvasStrings :jm_getInstance_0) :PAINT))) :else (throw jt)))))))
(JR/signature 'PathAnimation :jm_paintXY_3 "Ljavax/microedition/lcdui/Graphics;II" 'jm_paintXY_3)



