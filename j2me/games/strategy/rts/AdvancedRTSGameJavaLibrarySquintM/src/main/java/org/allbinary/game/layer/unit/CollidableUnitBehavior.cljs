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

(ns CollidableUnitBehavior (:require-macros [JR]))

(JR/register 'CollidableUnitBehavior 'CollidableRTSBehavior '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :layerPartialCellPositionsUtil nil)
  (JR/fdefault this :simpleSteeringVisitor nil)
    (JR/fset this :layerPartialCellPositionsUtil (JR/scall 'LayerPartialCellPositionsUtil :jm_getInstance_0))
    (JR/fset this :simpleSteeringVisitor (CollidableUnitBehavior_SimpleSteeringVisitor/jnew_0 this))
  this)

    
(defn jinit_1 [this p_collidable]
  (let [ l_collidable (volatile! p_collidable)]
        (CollidableRTSBehavior/jinit_1 this @l_collidable) (jinitfields this))
  this)

(defn jnew_1 [p_collidable ]
  (let [o (JR/alloc 'CollidableUnitBehavior)] (jinit_1 o p_collidable) o))

    
(defn jm_collideNone_2 [this p_ownerLayer p_collidableInterfaceCompositeInterface]
  (let [ l_ownerLayer (volatile! p_ownerLayer) l_collidableInterfaceCompositeInterface (volatile! p_collidableInterfaceCompositeInterface) l_rtsLayer (volatile! nil)]
        (JR/invoke this :jm_chase_2 @l_ownerLayer @l_collidableInterfaceCompositeInterface)
        (vreset! l_rtsLayer @l_collidableInterfaceCompositeInterface)
        (if (== (JR/invoke @l_rtsLayer :jm_getType_0) (JR/scall 'UnitLayer :jm_getStaticType_0))
            (do
            (JR/invoke this :jm_collideUnit_2 @l_ownerLayer @l_rtsLayer)))))
(JR/signature 'CollidableUnitBehavior :jm_collideNone_2 "Lorg/allbinary/game/layer/CollidableCompositeLayer;Lorg/allbinary/game/layer/CollidableCompositeLayer;" 'jm_collideNone_2)

    
(defn jm_steer_2 [this p_ownerLayer p_collidableInterfaceCompositeInterface]
  (let [ l_ownerLayer (volatile! p_ownerLayer) l_collidableInterfaceCompositeInterface (volatile! p_collidableInterfaceCompositeInterface) l_ownerUnitLayer (volatile! nil) l_unitLayer (volatile! nil) l_angleInfo2 (volatile! nil) l_angleInfo (volatile! nil) l_angle (volatile! nil)](JR/method
        (vreset! l_ownerUnitLayer @l_ownerLayer)
        (vreset! l_unitLayer @l_collidableInterfaceCompositeInterface)
        (vreset! l_angleInfo2 (JR/invoke (JR/invoke @l_unitLayer :jm_getRotationAnimationInterface_0) :jm_getAngleInfoP_0))
        (vreset! l_angleInfo (JR/invoke (JR/invoke @l_ownerUnitLayer :jm_getRotationAnimationInterface_0) :jm_getAngleInfoP_0))
        (vreset! l_angle (int (JR/unchecked-subtract (JR/invoke @l_angleInfo :jm_getAngle_0) (JR/invoke @l_angleInfo2 :jm_getAngle_0))))
        (if (or (< @l_angle 90) (> @l_angle 270))
            (do
            (JR/jreturn true))
            (if (or (>= @l_angle 90) (<= @l_angle 270))
            (do
            (JR/invoke (JR/invoke @l_ownerUnitLayer :jm_getGameKeyEventList_0) :jm_add_1 (JR/invoke (JR/scall 'GameKeyEventFactory :jm_getInstance_0) :jm_getInstanceForKey_2 @l_ownerUnitLayer (JR/sget 'Canvas "RIGHT")))
            (JR/jreturn false))))
        (JR/jthrow (JR/jvm-new java.lang.Exception "Error")))))
(JR/signature 'CollidableUnitBehavior :jm_steer_2 "Lorg/allbinary/game/layer/CollidableCompositeLayer;Lorg/allbinary/game/layer/CollidableCompositeLayer;" 'jm_steer_2)

    
(defn jm_chase_2 [this p_ownerLayer p_collidableInterfaceCompositeInterface]
  (let [ l_ownerLayer (volatile! p_ownerLayer) l_collidableInterfaceCompositeInterface (volatile! p_collidableInterfaceCompositeInterface) l_rtsLayer (volatile! nil) l_ownerUnitLayer (volatile! nil) l_list (volatile! nil)]
        (vreset! l_rtsLayer @l_collidableInterfaceCompositeInterface)
        (if (== (JR/invoke @l_rtsLayer :jm_getType_0) (JR/scall 'UnitLayer :jm_getStaticType_0))
            (do
            (if (not (JR/invoke (JR/invoke (JR/fget this :simpleSteeringVisitor) :jm_getList_0) :jm_contains_1 @l_collidableInterfaceCompositeInterface))
                (do
                (JR/invoke (JR/invoke (JR/fget this :simpleSteeringVisitor) :jm_getList_0) :jm_add_1 @l_collidableInterfaceCompositeInterface)))
            (vreset! l_ownerUnitLayer @l_ownerLayer)
            (vreset! l_list (JR/invoke (JR/invoke @l_ownerUnitLayer :jm_getUnitWaypointBehavior_0) :jm_getSteeringVisitorList_0))
            (if (not (JR/invoke @l_list :jm_contains_1 (JR/fget this :simpleSteeringVisitor)))
                (do
                (JR/invoke @l_list :jm_add_1 (JR/fget this :simpleSteeringVisitor))))))))
(JR/signature 'CollidableUnitBehavior :jm_chase_2 "Lorg/allbinary/game/layer/CollidableCompositeLayer;Lorg/allbinary/game/layer/CollidableCompositeLayer;" 'jm_chase_2)

    
(defn jm_collideUnit_2 [this p_ownerLayer p_unitLayer]
  (let [ l_ownerLayer (volatile! p_ownerLayer) l_unitLayer (volatile! p_unitLayer) l_ownerUnitLayer (volatile! nil) l_partialPositionList (volatile! nil) l_geographicMapCompositeInterface (volatile! nil) l_geographicMapInterface (volatile! nil) l_basicGeographicMap (volatile! nil) l_dropCellPositionHistory (volatile! nil) l_tiledLayerUtil (volatile! nil) l_tiledLayer (volatile! nil) l_diff (volatile! nil) l_x (volatile! nil) l_y (volatile! nil)]
        (vreset! l_ownerUnitLayer @l_ownerLayer)
        (vreset! l_partialPositionList (JR/scall 'UnitLayer :jm_getPartialpositionlist_0))
        (vreset! l_geographicMapCompositeInterface (JR/fget @l_ownerUnitLayer :allBinaryGameLayerManagerP))
        (vreset! l_geographicMapInterface (JR/aget* (JR/invoke @l_geographicMapCompositeInterface :jm_getGeographicMapInterface_0) 0))
        (vreset! l_basicGeographicMap @l_geographicMapInterface)
        (vreset! l_dropCellPositionHistory (JR/scall 'DropCellPositionHistory :jm_getInstance_0))
        (vreset! l_tiledLayerUtil (JR/scall 'TiledLayerUtil :jm_getInstance_0))
        (vreset! l_tiledLayer (JR/invoke @l_basicGeographicMap :jm_getAllBinaryTiledLayer_0))
        (if (and (< (JR/invoke @l_ownerLayer :jm_getXP_0) (JR/invoke @l_unitLayer :jm_getXP_0)) (> (JR/invoke @l_ownerLayer :jm_getX2_0) (JR/invoke @l_unitLayer :jm_getXP_0)))
            (do
            (vreset! l_diff (int (JR/unchecked-add (JR/invoke @l_ownerLayer :jm_getWidth_0) 1)))
            (JR/invoke (JR/fget this :layerPartialCellPositionsUtil) :jm_getAllDXY_5 @l_basicGeographicMap @l_ownerLayer (int (JR/unchecked-negate (JR/c2i @l_diff))) 0 @l_partialPositionList)
            (if (not (JR/invoke @l_dropCellPositionHistory :jm_anyCellPositionWithDrop_1 @l_partialPositionList))
                (do
                (vreset! l_x (int (JR/unchecked-subtract (JR/invoke @l_unitLayer :jm_getXP_0) @l_diff)))
                (vreset! l_y (JR/invoke @l_ownerLayer :jm_getYP_0))
                (vreset! l_x (JR/invoke @l_tiledLayerUtil :jm_keepOnMapX_3 @l_tiledLayer @l_x (JR/invoke @l_ownerLayer :jm_getWidth_0)))
                (vreset! l_y (JR/invoke @l_tiledLayerUtil :jm_keepOnMapY_3 @l_tiledLayer @l_y (JR/invoke @l_ownerLayer :jm_getHeight_0)))
                (JR/invoke @l_ownerLayer :jm_setPosition_3 @l_x @l_y (JR/invoke @l_ownerLayer :jm_getZP_0))))
            (JR/invoke (JR/fget this :layerPartialCellPositionsUtil) :jm_getAllDXY_5 @l_basicGeographicMap @l_unitLayer @l_diff 0 @l_partialPositionList)
            (if (not (JR/invoke @l_dropCellPositionHistory :jm_anyCellPositionWithDrop_1 @l_partialPositionList))
                (do
                (vreset! l_x (int (JR/unchecked-add (JR/invoke @l_unitLayer :jm_getXP_0) @l_diff)))
                (vreset! l_y (JR/invoke @l_unitLayer :jm_getYP_0))
                (vreset! l_x (JR/invoke @l_tiledLayerUtil :jm_keepOnMapX_3 @l_tiledLayer @l_x (JR/invoke @l_unitLayer :jm_getWidth_0)))
                (vreset! l_y (JR/invoke @l_tiledLayerUtil :jm_keepOnMapY_3 @l_tiledLayer @l_y (JR/invoke @l_unitLayer :jm_getHeight_0)))
                (JR/invoke @l_unitLayer :jm_setPosition_3 @l_x @l_y (JR/invoke @l_unitLayer :jm_getZP_0))))))
        (if (and (< (JR/invoke @l_ownerLayer :jm_getYP_0) (JR/invoke @l_unitLayer :jm_getYP_0)) (> (JR/invoke @l_ownerLayer :jm_getY2_0) (JR/invoke @l_unitLayer :jm_getYP_0)))
            (do
            (vreset! l_diff (int (JR/unchecked-add (JR/invoke @l_ownerLayer :jm_getHeight_0) 1)))
            (JR/invoke (JR/fget this :layerPartialCellPositionsUtil) :jm_getAllDXY_5 @l_basicGeographicMap @l_ownerLayer 0 (int (JR/unchecked-negate (JR/c2i @l_diff))) @l_partialPositionList)
            (if (not (JR/invoke @l_dropCellPositionHistory :jm_anyCellPositionWithDrop_1 @l_partialPositionList))
                (do
                (vreset! l_x (JR/invoke @l_ownerLayer :jm_getXP_0))
                (vreset! l_y (int (JR/unchecked-subtract (JR/invoke @l_unitLayer :jm_getYP_0) @l_diff)))
                (vreset! l_x (JR/invoke @l_tiledLayerUtil :jm_keepOnMapX_3 @l_tiledLayer @l_x (JR/invoke @l_ownerLayer :jm_getWidth_0)))
                (vreset! l_y (JR/invoke @l_tiledLayerUtil :jm_keepOnMapY_3 @l_tiledLayer @l_y (JR/invoke @l_ownerLayer :jm_getHeight_0)))
                (JR/invoke @l_ownerLayer :jm_setPosition_3 @l_x @l_y (JR/invoke @l_ownerLayer :jm_getZP_0))))
            (JR/invoke (JR/fget this :layerPartialCellPositionsUtil) :jm_getAllDXY_5 @l_basicGeographicMap @l_unitLayer 0 @l_diff @l_partialPositionList)
            (if (not (JR/invoke @l_dropCellPositionHistory :jm_anyCellPositionWithDrop_1 @l_partialPositionList))
                (do
                (vreset! l_x (JR/invoke @l_unitLayer :jm_getXP_0))
                (vreset! l_y (int (JR/unchecked-add (JR/invoke @l_unitLayer :jm_getYP_0) @l_diff)))
                (vreset! l_x (JR/invoke @l_tiledLayerUtil :jm_keepOnMapX_3 @l_tiledLayer @l_x (JR/invoke @l_unitLayer :jm_getWidth_0)))
                (vreset! l_y (JR/invoke @l_tiledLayerUtil :jm_keepOnMapY_3 @l_tiledLayer @l_y (JR/invoke @l_unitLayer :jm_getHeight_0)))
                (JR/invoke @l_unitLayer :jm_setPosition_3 @l_x @l_y (JR/invoke @l_unitLayer :jm_getZP_0))))))))
(JR/signature 'CollidableUnitBehavior :jm_collideUnit_2 "Lorg/allbinary/game/layer/CollidableCompositeLayer;Lorg/allbinary/game/layer/unit/UnitLayer;" 'jm_collideUnit_2)


(ns CollidableUnitBehavior_SimpleSteeringVisitor (:require-macros [JR]))

(JR/register 'CollidableUnitBehavior_SimpleSteeringVisitor 'SteeringVisitor '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  (SteeringVisitor/jinit_0 this)
  (jinitfields this))

(defn jnew_0 [jouter ]
  (let [o (JR/alloc 'CollidableUnitBehavior_SimpleSteeringVisitor)] (JR/fset o :jouter jouter) (jinit_0 o) o))

        
(defn jm_visit_1 [this p_anyType]
  (let [ l_anyType (volatile! p_anyType) l_logUtil (volatile! nil) l_ownerLayer (volatile! nil) l_allbinaryLayer (volatile! nil) l_clear (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
            (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
            (try (do
                (vreset! l_ownerLayer @l_anyType)
                (if (> (JR/invoke (JR/invoke this :jm_getList_0) :jm_size_0) 0)
                    (do
                    (vreset! l_allbinaryLayer (JR/invoke (JR/invoke this :jm_getList_0) :jm_get_1 0))
                    (vreset! l_clear (JR/invoke (JR/enclosing this 'CollidableUnitBehavior) :jm_steer_2 @l_ownerLayer @l_allbinaryLayer))
                    (if @l_clear
                        (do
                        (JR/invoke (JR/invoke this :jm_getList_0) :jm_clear_0)
                        (JR/jreturn (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))))
                    (JR/jreturn (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :TRUE))))
                (JR/jreturn (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT)))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this "visit" @l_e)
                (JR/jreturn (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))) :else (throw jt))))))))
(JR/signature 'CollidableUnitBehavior_SimpleSteeringVisitor :jm_visit_1 "Ljava/lang/Object;" 'jm_visit_1)



