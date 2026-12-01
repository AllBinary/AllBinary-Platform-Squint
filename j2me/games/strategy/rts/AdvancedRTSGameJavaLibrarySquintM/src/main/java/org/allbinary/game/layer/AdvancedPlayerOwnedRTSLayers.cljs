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
;; package org.allbinary.game.layer

(ns AdvancedPlayerOwnedRTSLayers (:require-macros [JR]))

(JR/register 'AdvancedPlayerOwnedRTSLayers 'PlayerOwnedRTSLayers '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :unitsList nil)
  (JR/fdefault this :waypointsList nil)
  (JR/fdefault this :buildingList nil)
  (JR/fdefault this :baseList nil)
  (JR/fdefault this :garrisonList nil)
  (JR/fdefault this :houseList nil)
  (JR/fdefault this :labList nil)
  (JR/fdefault this :factoryList nil)
    (JR/fset this :unitsList (BasicArrayListD/jnew_0))
    (JR/fset this :waypointsList (BasicArrayListD/jnew_0))
    (JR/fset this :buildingList (BasicArrayListD/jnew_0))
    (JR/fset this :baseList (BasicArrayListD/jnew_0))
    (JR/fset this :garrisonList (BasicArrayListD/jnew_0))
    (JR/fset this :houseList (BasicArrayListD/jnew_0))
    (JR/fset this :labList (BasicArrayListD/jnew_0))
    (JR/fset this :factoryList (BasicArrayListD/jnew_0))
  this)

(defn jinit_0 [this]
  (PlayerOwnedRTSLayers/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AdvancedPlayerOwnedRTSLayers)] (jinit_0 o) o))

    
(defn jm_addUnit_1 [this p_rtsLayer]
  (let [ l_rtsLayer (volatile! p_rtsLayer)]
        (JR/invoke (JR/fget this :unitsList) :jm_add_1 @l_rtsLayer)
        (JR/invoke (JR/fget this :rtsLayerList) :jm_add_1 @l_rtsLayer)))
(JR/signature 'AdvancedPlayerOwnedRTSLayers :jm_addUnit_1 "Lorg/allbinary/game/layer/RTSLayer;" 'jm_addUnit_1)

    
(defn jm_addWaypoint_1 [this p_rtsLayer]
  (let [ l_rtsLayer (volatile! p_rtsLayer)]
        (JR/invoke (JR/fget this :waypointsList) :jm_add_1 @l_rtsLayer)
        (JR/invoke (JR/fget this :rtsLayerList) :jm_add_1 @l_rtsLayer)))
(JR/signature 'AdvancedPlayerOwnedRTSLayers :jm_addWaypoint_1 "Lorg/allbinary/game/layer/RTSLayer;" 'jm_addWaypoint_1)

    
(defn jm_addBase_1 [this p_rtsLayer]
  (let [ l_rtsLayer (volatile! p_rtsLayer)]
        (JR/invoke (JR/fget this :baseList) :jm_add_1 @l_rtsLayer)
        (JR/invoke (JR/fget this :buildingList) :jm_add_1 @l_rtsLayer)
        (JR/invoke (JR/fget this :rtsLayerList) :jm_add_1 @l_rtsLayer)))
(JR/signature 'AdvancedPlayerOwnedRTSLayers :jm_addBase_1 "Lorg/allbinary/game/layer/RTSLayer;" 'jm_addBase_1)

    
(defn jm_addGarrison_1 [this p_rtsLayer]
  (let [ l_rtsLayer (volatile! p_rtsLayer)]
        (JR/invoke (JR/fget this :garrisonList) :jm_add_1 @l_rtsLayer)
        (JR/invoke (JR/fget this :buildingList) :jm_add_1 @l_rtsLayer)
        (JR/invoke (JR/fget this :rtsLayerList) :jm_add_1 @l_rtsLayer)))
(JR/signature 'AdvancedPlayerOwnedRTSLayers :jm_addGarrison_1 "Lorg/allbinary/game/layer/RTSLayer;" 'jm_addGarrison_1)

    
(defn jm_addHouse_1 [this p_rtsLayer]
  (let [ l_rtsLayer (volatile! p_rtsLayer)]
        (JR/invoke (JR/fget this :houseList) :jm_add_1 @l_rtsLayer)
        (JR/invoke (JR/fget this :buildingList) :jm_add_1 @l_rtsLayer)
        (JR/invoke (JR/fget this :rtsLayerList) :jm_add_1 @l_rtsLayer)))
(JR/signature 'AdvancedPlayerOwnedRTSLayers :jm_addHouse_1 "Lorg/allbinary/game/layer/RTSLayer;" 'jm_addHouse_1)

    
(defn jm_addLab_1 [this p_rtsLayer]
  (let [ l_rtsLayer (volatile! p_rtsLayer)]
        (JR/invoke (JR/fget this :labList) :jm_add_1 @l_rtsLayer)
        (JR/invoke (JR/fget this :buildingList) :jm_add_1 @l_rtsLayer)
        (JR/invoke (JR/fget this :rtsLayerList) :jm_add_1 @l_rtsLayer)))
(JR/signature 'AdvancedPlayerOwnedRTSLayers :jm_addLab_1 "Lorg/allbinary/game/layer/RTSLayer;" 'jm_addLab_1)

    
(defn jm_addFactory_1 [this p_rtsLayer]
  (let [ l_rtsLayer (volatile! p_rtsLayer)]
        (JR/invoke (JR/fget this :factoryList) :jm_add_1 @l_rtsLayer)
        (JR/invoke (JR/fget this :buildingList) :jm_add_1 @l_rtsLayer)
        (JR/invoke (JR/fget this :rtsLayerList) :jm_add_1 @l_rtsLayer)))
(JR/signature 'AdvancedPlayerOwnedRTSLayers :jm_addFactory_1 "Lorg/allbinary/game/layer/RTSLayer;" 'jm_addFactory_1)

    
(defn jm_removeUnit_1 [this p_gameLayer]
  (let [ l_gameLayer (volatile! p_gameLayer)]
        (JR/invoke (JR/fget this :unitsList) :jm_remove_1 @l_gameLayer)
        (JR/invoke (JR/fget this :rtsLayerList) :jm_remove_1 @l_gameLayer)))
(JR/signature 'AdvancedPlayerOwnedRTSLayers :jm_removeUnit_1 "Lorg/allbinary/game/layer/AllBinaryGameLayer;" 'jm_removeUnit_1)

    
(defn jm_removeWaypoint_1 [this p_gameLayer]
  (let [ l_gameLayer (volatile! p_gameLayer)]
        (JR/invoke (JR/fget this :waypointsList) :jm_remove_1 @l_gameLayer)
        (JR/invoke (JR/fget this :rtsLayerList) :jm_remove_1 @l_gameLayer)))
(JR/signature 'AdvancedPlayerOwnedRTSLayers :jm_removeWaypoint_1 "Lorg/allbinary/game/layer/AllBinaryGameLayer;" 'jm_removeWaypoint_1)

    
(defn jm_getUnitsList_0 [this]
  (let []
        (JR/fget this :unitsList)))

    
(defn jm_getWaypointsList_0 [this]
  (let []
        (JR/fget this :waypointsList)))

    
(defn jm_getBaseList_0 [this]
  (let []
        (JR/fget this :baseList)))

    
(defn jm_getGarrisonList_0 [this]
  (let []
        (JR/fget this :garrisonList)))

    
(defn jm_getHouseList_0 [this]
  (let []
        (JR/fget this :houseList)))

    
(defn jm_getLabList_0 [this]
  (let []
        (JR/fget this :labList)))

    
(defn jm_getFactoryList_0 [this]
  (let []
        (JR/fget this :factoryList)))

    
(defn jm_getTotalBuildings_0 [this]
  (let []
        (int (JR/unchecked-add (int (JR/unchecked-add (int (JR/unchecked-add (int (JR/unchecked-add (JR/invoke (JR/fget this :baseList) :jm_size_0) (JR/invoke (JR/fget this :garrisonList) :jm_size_0))) (JR/invoke (JR/fget this :houseList) :jm_size_0))) (JR/invoke (JR/fget this :labList) :jm_size_0))) (JR/invoke (JR/fget this :factoryList) :jm_size_0)))))

    
(defn jm_removeBuilding_1 [this p_layerInterface]
  (let [ l_layerInterface (volatile! p_layerInterface)]
        (JR/invoke (JR/fget this :buildingList) :jm_add_1 @l_layerInterface)
        (if (JR/invoke (JR/invoke this :jm_getBaseList_0) :jm_remove_1 @l_layerInterface)
            (do
            (JR/invoke (JR/fget this :rtsLayerList) :jm_remove_1 @l_layerInterface))
            (if (JR/invoke (JR/invoke this :jm_getFactoryList_0) :jm_remove_1 @l_layerInterface)
            (do
            (JR/invoke (JR/fget this :rtsLayerList) :jm_remove_1 @l_layerInterface))
            (if (JR/invoke (JR/invoke this :jm_getGarrisonList_0) :jm_remove_1 @l_layerInterface)
            (do
            (JR/invoke (JR/fget this :rtsLayerList) :jm_remove_1 @l_layerInterface))
            (if (JR/invoke (JR/invoke this :jm_getLabList_0) :jm_remove_1 @l_layerInterface)
            (do
            (JR/invoke (JR/fget this :rtsLayerList) :jm_remove_1 @l_layerInterface))
            (if (JR/invoke (JR/invoke this :jm_getHouseList_0) :jm_remove_1 @l_layerInterface)
            (do
            (JR/invoke (JR/fget this :rtsLayerList) :jm_remove_1 @l_layerInterface)))))))))
(JR/signature 'AdvancedPlayerOwnedRTSLayers :jm_removeBuilding_1 "Lorg/allbinary/game/layer/AllBinaryGameLayer;" 'jm_removeBuilding_1)

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke-super 'PlayerOwnedRTSLayers this :jm_toString_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Bases: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke (JR/invoke this :jm_getBaseList_0) :jm_size_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Factory: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke (JR/invoke this :jm_getFactoryList_0) :jm_size_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Garrison: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke (JR/invoke this :jm_getGarrisonList_0) :jm_size_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Labs: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke (JR/invoke this :jm_getLabList_0) :jm_size_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Houses: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke (JR/invoke this :jm_getHouseList_0) :jm_size_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Waypoints: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke (JR/invoke this :jm_getWaypointsList_0) :jm_size_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Units: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke (JR/invoke this :jm_getUnitsList_0) :jm_size_0))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_getBuildingList_0 [this]
  (let []
        (JR/fget this :buildingList)))



