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
;; package org.allbinary.game.layer.weapon

(ns WeaponLayerArrayLayerCircularStaticPool (:require-macros [JR]))

(JR/register 'WeaponLayerArrayLayerCircularStaticPool nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (WeaponLayerArrayLayerCircularStaticPool/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :MAX 0)
  (JR/fdefault this :circularIndexUtil nil)
  (JR/fdefault this :WEAPONLAYER_ARRAY nil)
  (JR/fdefault this :TWO_WEAPONLAYER_ARRAY nil)
  (JR/fdefault this :THREE_WEAPONLAYER_ARRAY nil)
    (JR/fset this :MAX 5)
    (JR/fset this :circularIndexUtil (JR/scall 'CircularIndexUtil :jm_createInstance_1 (JR/fget this :MAX)))
    (JR/fset this :WEAPONLAYER_ARRAY (JR/anew "Object" 2 (JR/imul (JR/fget this :MAX) 2)))
    (JR/fset this :TWO_WEAPONLAYER_ARRAY (JR/anew "Object" 2 (JR/fget this :MAX)))
    (JR/fset this :THREE_WEAPONLAYER_ARRAY (JR/anew "Object" 2 (JR/fget this :MAX)))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'WeaponLayerArrayLayerCircularStaticPool)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (WeaponLayerArrayLayerCircularStaticPool/jstatic_instance)))

    
(defn jm_init_0 [this]
  (let [ l_index (volatile! nil)]
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/fget this :MAX)) (do (JR/vinc l_index 1 :int false))
            (JR/aset* (JR/fget this :WEAPONLAYER_ARRAY) @l_index (JR/anew "Object" 1 1))
            (JR/aset* (JR/fget this :TWO_WEAPONLAYER_ARRAY) @l_index (JR/anew "Object" 1 2))
            (JR/aset* (JR/fget this :THREE_WEAPONLAYER_ARRAY) @l_index (JR/anew "Object" 1 3))))
        (JR/fset this :WEAPONLAYER_ARRAY (JR/fget this :WEAPONLAYER_ARRAY))
        (JR/fset this :TWO_WEAPONLAYER_ARRAY (JR/fget this :TWO_WEAPONLAYER_ARRAY))
        (JR/fset this :THREE_WEAPONLAYER_ARRAY (JR/fget this :THREE_WEAPONLAYER_ARRAY))))

    
(defn jm_getWeaponLayerArrays_1 [this p_size]
  (let [ l_size p_size](JR/method
        (if (== l_size 1)
            (do
            (JR/jreturn (JR/fget this :WEAPONLAYER_ARRAY)))
            (if (== l_size 2)
            (do
            (JR/jreturn (JR/fget this :TWO_WEAPONLAYER_ARRAY)))
            (if (== l_size 3)
            (do
            (JR/jreturn (JR/fget this :THREE_WEAPONLAYER_ARRAY))))))
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException)))))
(JR/signature 'WeaponLayerArrayLayerCircularStaticPool :jm_getWeaponLayerArrays_1 "I" 'jm_getWeaponLayerArrays_1)

    
(defn jm_getInstanceArray_1 [this p_size]
  (let [ l_size p_size l_weaponLayerArray (volatile! nil)]
        (vreset! l_weaponLayerArray (JR/aget* (WeaponLayerArrayLayerCircularStaticPool/jm_getWeaponLayerArrays_1 this l_size) (JR/invoke (JR/fget this :circularIndexUtil) :jm_getIndex_0)))
        (JR/invoke (JR/fget this :circularIndexUtil) :jm_next_0)
        @l_weaponLayerArray))
(JR/signature 'WeaponLayerArrayLayerCircularStaticPool :jm_getInstanceArray_1 "I" 'jm_getInstanceArray_1)



