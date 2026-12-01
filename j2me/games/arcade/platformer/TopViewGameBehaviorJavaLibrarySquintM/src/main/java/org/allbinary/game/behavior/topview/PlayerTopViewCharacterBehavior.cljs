;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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
;; package org.allbinary.game.behavior.topview

(ns PlayerTopViewCharacterBehavior (:require-macros [JR]))

(JR/register 'PlayerTopViewCharacterBehavior 'TopViewCharacterBehavior '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  (TopViewCharacterBehavior/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'PlayerTopViewCharacterBehavior)] (jinit_0 o) o))

    
(defn jm_terrainEvent_6 [this p_layer p_direction p_x p_y p_geographicMapInterfaceArray p_geographicMapCellPosition]
  (let [ l_layer (volatile! p_layer) l_direction (volatile! p_direction) l_x (volatile! p_x) l_y (volatile! p_y) l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
        (JR/invoke (JR/scall 'TrackingEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/invoke (JR/scall 'TrackingEventCircularStaticPool :jm_getInstance_0) :jm_getNextInstance_1 @l_layer))))
(JR/signature 'PlayerTopViewCharacterBehavior :jm_terrainEvent_6 "Lorg/allbinary/layer/AllBinaryLayer;Lorg/allbinary/direction/Direction;II[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_terrainEvent_6)

    
(defn jm_terrainMove_4 [this p_layer p_geographicMapInterfaceArray p_x p_y]
  (let [ l_layer (volatile! p_layer) l_geographicMapInterfaceArray (volatile! p_geographicMapInterfaceArray) l_x (volatile! p_x) l_y (volatile! p_y) l_basicGeographicMapUtil (volatile! nil)]
        (vreset! l_basicGeographicMapUtil (JR/scall 'BasicGeographicMapUtil :jm_getInstance_0))
        (JR/invoke @l_basicGeographicMapUtil :jm_setPosition_3 @l_geographicMapInterfaceArray @l_x @l_y)))
(JR/signature 'PlayerTopViewCharacterBehavior :jm_terrainMove_4 "Lorg/allbinary/layer/AllBinaryLayer;[Lorg/allbinary/media/graphics/geography/map/BasicGeographicMap;II" 'jm_terrainMove_4)

    
(defn jm_moveIfOnScreen_3 [this p_layer p_ax p_ay]
  (let [ l_layer (volatile! p_layer) l_ax (volatile! p_ax) l_ay (volatile! p_ay)]
        nil))
(JR/signature 'PlayerTopViewCharacterBehavior :jm_moveIfOnScreen_3 "Lorg/allbinary/layer/AllBinaryLayer;II" 'jm_moveIfOnScreen_3)

    
(defn jm_isTiledLayerMoveable_3 [this p_terrainTiledLayer p_x p_y]
  (let [ l_terrainTiledLayer (volatile! p_terrainTiledLayer) l_x (volatile! p_x) l_y (volatile! p_y)]
        (and (or (< (int (JR/unchecked-add (JR/invoke @l_terrainTiledLayer :jm_getXP_0) (JR/invoke (JR/scall 'DisplayInfoSingleton :jm_getInstance_0) :jm_getLastWidth_0))) (JR/invoke @l_terrainTiledLayer :jm_getWidth_0)) (< @l_x 0)) (or (> (JR/invoke @l_terrainTiledLayer :jm_getXP_0) 0) (> @l_x 0)))))
(JR/signature 'PlayerTopViewCharacterBehavior :jm_isTiledLayerMoveable_3 "Lorg/allbinary/game/layer/AllBinaryTiledLayer;II" 'jm_isTiledLayerMoveable_3)



