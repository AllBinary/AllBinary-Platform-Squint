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

(ns RTSLayerUtil (:require-macros [JR]))

(JR/register 'RTSLayerUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (RTSLayerUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :groupCommonFactory nil)
  (JR/fdefault this :MAX_RELOAD_TIME 0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :groupCommonFactory (JR/scall 'GroupCommonFactory :jm_getInstance_0))
    (JR/fset this :MAX_RELOAD_TIME (JR/ldiv java.lang.Integer/MAX_VALUE 100000))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'RTSLayerUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (RTSLayerUtil/jstatic_instance)))

    
(defn jm_createWeaponProperties_3 [this p_weaponProperties p_currentLevel p_lastLevel]
  (let [ l_weaponProperties (volatile! p_weaponProperties) l_currentLevel (volatile! p_currentLevel) l_lastLevel (volatile! p_lastLevel) l_reloadTime (volatile! nil) l_newWeaponProperties (volatile! nil)]
        (vreset! l_reloadTime (JR/invoke @l_weaponProperties :jm_getReloadTime_0))
        (if (> @l_lastLevel @l_currentLevel)
            (do
            (vreset! l_reloadTime (JR/unchecked-add @l_reloadTime 50)))
            (if (< @l_lastLevel @l_currentLevel)
            (do
            (vreset! l_reloadTime (JR/unchecked-subtract @l_reloadTime 50)))))
        (vreset! l_newWeaponProperties (WeaponProperties/jnew_5 @l_reloadTime (JR/invoke @l_weaponProperties :jm_getTargetingTime_0) (JR/invoke (JR/invoke @l_weaponProperties :jm_getSpeed_0) :jm_getUnscaled_0) (JR/imul (JR/idiv (JR/invoke @l_weaponProperties :jm_getDamage_0) @l_lastLevel) @l_currentLevel) (JR/invoke @l_weaponProperties :jm_getDissipation_0)))
        @l_newWeaponProperties))
(JR/signature 'RTSLayerUtil :jm_createWeaponProperties_3 "Lorg/allbinary/game/combat/weapon/WeaponProperties;II" 'jm_createWeaponProperties_3)

    
(defn jm_downgrade_1 [this p_rtsLayer]
  (let [ l_rtsLayer (volatile! p_rtsLayer) l_partInterfaceArray (volatile! nil) l_size (volatile! nil) l_partInterface (volatile! nil) l_index (volatile! nil)]
        (JR/invoke @l_rtsLayer :jm_setLevel_1 (int (JR/unchecked-subtract (JR/invoke @l_rtsLayer :jm_getLevel_0) 1)))
        (vreset! l_partInterfaceArray (JR/invoke @l_rtsLayer :jm_getPartInterfaceArray_0))
        (vreset! l_size (JR/alen @l_partInterfaceArray))
        (vreset! l_partInterface nil)
        (do (vreset! l_index @l_size)
            (JR/jfor false false (>= (JR/vinc l_index -1 :int false) 0) (do )
            (vreset! l_partInterface (JR/aget* @l_partInterfaceArray @l_index))
            (JR/invoke @l_partInterface :jm_setWeaponProperties_1 (JR/invoke this :jm_createWeaponProperties_3 (JR/invoke @l_partInterface :jm_getWeaponProperties_0) (JR/invoke @l_rtsLayer :jm_getLevel_0) (int (JR/unchecked-add (JR/invoke @l_rtsLayer :jm_getLevel_0) 1))))))
        (JR/invoke @l_rtsLayer :jm_select_0)))
(JR/signature 'RTSLayerUtil :jm_downgrade_1 "Lorg/allbinary/game/layer/RTSLayer;" 'jm_downgrade_1)

    
(defn jm_upgrade_1 [this p_rtsLayer]
  (let [ l_rtsLayer (volatile! p_rtsLayer) l_partInterfaceArray (volatile! nil) l_size (volatile! nil) l_partInterface (volatile! nil) l_index (volatile! nil)]
        (JR/invoke @l_rtsLayer :jm_setLevel_1 (int (JR/unchecked-add (JR/invoke @l_rtsLayer :jm_getLevel_0) 1)))
        (vreset! l_partInterfaceArray (JR/invoke @l_rtsLayer :jm_getPartInterfaceArray_0))
        (vreset! l_size (JR/alen @l_partInterfaceArray))
        (vreset! l_partInterface nil)
        (do (vreset! l_index @l_size)
            (JR/jfor false false (>= (JR/vinc l_index -1 :int false) 0) (do )
            (vreset! l_partInterface (JR/aget* @l_partInterfaceArray @l_index))
            (JR/invoke @l_partInterface :jm_setWeaponProperties_1 (JR/invoke this :jm_createWeaponProperties_3 (JR/invoke @l_partInterface :jm_getWeaponProperties_0) (JR/invoke @l_rtsLayer :jm_getLevel_0) (int (JR/unchecked-subtract (JR/invoke @l_rtsLayer :jm_getLevel_0) 1))))))
        (JR/invoke @l_rtsLayer :jm_select_0)))
(JR/signature 'RTSLayerUtil :jm_upgrade_1 "Lorg/allbinary/game/layer/RTSLayer;" 'jm_upgrade_1)

    
(defn jm_getCostExponential_1 [this p_cost]
  (let [ l_cost (volatile! p_cost)]
        (JR/ldiv (JR/unchecked-multiply (JR/unchecked-multiply @l_cost @l_cost) @l_cost) (JR/unchecked-multiply @l_cost 1000))))
(JR/signature 'RTSLayerUtil :jm_getCostExponential_1 "J" 'jm_getCostExponential_1)

    
(defn jm_getWeaponPropertiesCost_1 [this p_weaponProperties]
  (let [ l_weaponProperties (volatile! p_weaponProperties) l_cost (volatile! nil)]
        (vreset! l_cost (JR/unchecked-add (int (JR/unchecked-add (JR/invoke @l_weaponProperties :jm_getDamage_0) (JR/invoke @l_weaponProperties :jm_getRange_0))) (JR/lshr (JR/ldiv (JR/fget this :MAX_RELOAD_TIME) (JR/invoke @l_weaponProperties :jm_getReloadTime_0)) 1)))
        (vreset! l_cost (JR/invoke this :jm_getCostExponential_1 @l_cost))
        (JR/i32 @l_cost)))
(JR/signature 'RTSLayerUtil :jm_getWeaponPropertiesCost_1 "Lorg/allbinary/game/combat/weapon/WeaponProperties;" 'jm_getWeaponPropertiesCost_1)

    
(defn jm_getCost_1 [this p_rtsLayer]
  (let [ l_rtsLayer (volatile! p_rtsLayer) l_total (volatile! nil) l_partInterfaceArray (volatile! nil) l_size (volatile! nil) l_partInterface (volatile! nil) l_weaponProperties (volatile! nil) l_index (volatile! nil)]
        (vreset! l_total 0)
        (vreset! l_partInterfaceArray (JR/invoke @l_rtsLayer :jm_getPartInterfaceArray_0))
        (vreset! l_size (JR/alen @l_partInterfaceArray))
        (vreset! l_partInterface nil)
        (vreset! l_weaponProperties nil)
        (do (vreset! l_index (int (JR/unchecked-subtract @l_size 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_partInterface (JR/aget* @l_partInterfaceArray @l_index))
            (vreset! l_weaponProperties (JR/invoke @l_partInterface :jm_getWeaponProperties_0))
            (vreset! l_total (int (JR/unchecked-add @l_total (JR/invoke this :jm_getWeaponPropertiesCost_1 @l_weaponProperties))))))
        @l_total))
(JR/signature 'RTSLayerUtil :jm_getCost_1 "Lorg/allbinary/game/layer/RTSLayer;" 'jm_getCost_1)

    
(defn jm_getDowngradeCost_1 [this p_rtsLayer]
  (let [ l_rtsLayer (volatile! p_rtsLayer) l_partInterfaceArray (volatile! nil) l_size (volatile! nil) l_downgradeCost (volatile! nil) l_partInterface (volatile! nil) l_weaponProperties (volatile! nil) l_downgradeWeaponCost (volatile! nil) l_currentWeaponCost (volatile! nil) l_index (volatile! nil)]
        (vreset! l_partInterfaceArray (JR/invoke @l_rtsLayer :jm_getPartInterfaceArray_0))
        (vreset! l_size (JR/alen @l_partInterfaceArray))
        (vreset! l_downgradeCost 0)
        (vreset! l_partInterface nil)
        (vreset! l_weaponProperties nil)
        (vreset! l_downgradeWeaponCost 0)
        (vreset! l_currentWeaponCost 0)
        (do (vreset! l_index (int (JR/unchecked-subtract @l_size 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_partInterface (JR/aget* @l_partInterfaceArray @l_index))
            (vreset! l_weaponProperties (JR/invoke @l_partInterface :jm_getWeaponProperties_0))
            (vreset! l_downgradeWeaponCost (JR/invoke this :jm_getWeaponPropertiesCost_1 (JR/invoke this :jm_createWeaponProperties_3 @l_weaponProperties (int (JR/unchecked-subtract (JR/invoke @l_rtsLayer :jm_getLevel_0) 1)) (JR/invoke @l_rtsLayer :jm_getLevel_0))))
            (vreset! l_currentWeaponCost (JR/invoke this :jm_getWeaponPropertiesCost_1 @l_weaponProperties))
            (vreset! l_downgradeCost (int (JR/unchecked-add @l_downgradeCost (int (JR/unchecked-subtract @l_currentWeaponCost @l_downgradeWeaponCost)))))))
        (vreset! l_downgradeCost (JR/idiv (JR/imul @l_downgradeCost 9) 10))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Total Cost: ") :jm_appendint_1 @l_downgradeCost)) this "getDowngradeCost")
        @l_downgradeCost))
(JR/signature 'RTSLayerUtil :jm_getDowngradeCost_1 "Lorg/allbinary/game/layer/RTSLayer;" 'jm_getDowngradeCost_1)

    
(defn jm_getUpgradeCost_1 [this p_rtsLayer]
  (let [ l_rtsLayer (volatile! p_rtsLayer) l_upgradeCost (volatile! nil) l_partInterfaceArray (volatile! nil) l_size (volatile! nil) l_partInterface (volatile! nil) l_weaponProperties (volatile! nil) l_upgradedWeaponCost (volatile! nil) l_currentWeaponCost (volatile! nil) l_index (volatile! nil)]
        (vreset! l_upgradeCost 0)
        (vreset! l_partInterfaceArray (JR/invoke @l_rtsLayer :jm_getPartInterfaceArray_0))
        (vreset! l_size (JR/alen @l_partInterfaceArray))
        (vreset! l_partInterface nil)
        (vreset! l_weaponProperties nil)
        (vreset! l_upgradedWeaponCost 0)
        (vreset! l_currentWeaponCost 0)
        (do (vreset! l_index (int (JR/unchecked-subtract @l_size 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_partInterface (JR/aget* @l_partInterfaceArray @l_index))
            (vreset! l_weaponProperties (JR/invoke @l_partInterface :jm_getWeaponProperties_0))
            (vreset! l_upgradedWeaponCost (JR/invoke this :jm_getWeaponPropertiesCost_1 (JR/invoke this :jm_createWeaponProperties_3 @l_weaponProperties (int (JR/unchecked-add (JR/invoke @l_rtsLayer :jm_getLevel_0) 1)) (JR/invoke @l_rtsLayer :jm_getLevel_0))))
            (vreset! l_currentWeaponCost (JR/invoke this :jm_getWeaponPropertiesCost_1 @l_weaponProperties))
            (vreset! l_upgradeCost (int (JR/unchecked-add @l_upgradeCost (int (JR/unchecked-subtract @l_upgradedWeaponCost @l_currentWeaponCost)))))))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Total Cost: ") :jm_appendint_1 @l_upgradeCost)) this "getUpgradeCost")
        @l_upgradeCost))
(JR/signature 'RTSLayerUtil :jm_getUpgradeCost_1 "Lorg/allbinary/game/layer/RTSLayer;" 'jm_getUpgradeCost_1)

    
(defn jm_destroyAndClear_1 [this p_list]
  (let [ l_list (volatile! p_list) l_rtsLayer (volatile! nil) l_index (volatile! nil)]
        (vreset! l_rtsLayer nil)
        (do (vreset! l_index (int (JR/unchecked-subtract (JR/invoke @l_list :jm_size_0) 1)))
            (JR/jfor false false (>= @l_index 0) (do (JR/vinc l_index -1 :int false))
            (vreset! l_rtsLayer (JR/invoke @l_list :jm_get_1 @l_index))
            (JR/invoke @l_rtsLayer :jm_setDestroyed_1 true)))
        (JR/invoke @l_list :jm_clear_0)))
(JR/signature 'RTSLayerUtil :jm_destroyAndClear_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_destroyAndClear_1)

    
(defn jm_createFakeRTSLayerHashtable_1 [this p_baseRaceTrackGeographicMap]
  (let [ l_baseRaceTrackGeographicMap (volatile! p_baseRaceTrackGeographicMap) l_hashtable (volatile! nil) l_layerManager (volatile! nil)]
        (vreset! l_hashtable (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashtable_0))
        (vreset! l_layerManager (FakeLayerManager/jnew_1 (JR/sget 'GameInfo "NONE")))
        (JR/invoke @l_layerManager :jm_setGeographicMapInterface_1 (JR/afrom "Object" 1 [@l_baseRaceTrackGeographicMap]))
        (JR/invoke @l_hashtable :jm_put_2 (JR/sget 'AllBinaryGameLayerManager "ID") @l_layerManager)
        (JR/invoke @l_hashtable :jm_put_2 (JR/fget (JR/scall 'DirectionFactory :jm_getInstance_0) :NAME) (JR/fget (JR/scall 'DirectionFactory :jm_getInstance_0) :LEFT))
        (JR/invoke @l_hashtable :jm_put_2 (JR/fget (JR/fget this :groupCommonFactory) :ID) (JR/fget (JR/scall 'BasicGroupFactory :jm_getInstance_0) :NONE_ARRAY))
        @l_hashtable))
(JR/signature 'RTSLayerUtil :jm_createFakeRTSLayerHashtable_1 "Lorg/allbinary/media/graphics/geography/map/racetrack/BaseRaceTrackGeographicMap;" 'jm_createFakeRTSLayerHashtable_1)



