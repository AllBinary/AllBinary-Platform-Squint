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
;; package org.allbinary.graphics.color

(ns BasicColorCacheFactory (:require-macros [JR]))

(JR/register 'BasicColorCacheFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (BasicColorCacheFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :hashtable nil)
    (JR/fset this :lockObject (JR/jvm-new java.lang.Object))
    (JR/fset this :hashtable (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashtable_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (BasicColorCacheFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'BasicColorCacheFactory)] (jinit_0 o) o))

    
(defn jm_add_1 [this p_basicDefaultColor]
  (let [ l_basicDefaultColor p_basicDefaultColor]
        (JR/invoke (JR/fget this :hashtable) :jm_put_2 (long (JR/invoke l_basicDefaultColor :jm_intValue_0)) l_basicDefaultColor)))
(JR/signature 'BasicColorCacheFactory :jm_add_1 "Lorg/allbinary/graphics/color/BasicColor;" 'jm_add_1)

    
(defn jm_getAndOrCreate_1 [this p_integer]
  (let [ l_integer p_integer l_basicColor (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_basicColor (JR/invoke (JR/fget this :hashtable) :jm_get_1 l_integer))
            (if (nil? @l_basicColor)
                (do
                (vreset! l_basicColor (JR/invoke (JR/scall 'BasicColorFactory :jm_getInstance_0) :jm_createInstance_1 (JR/invoke l_integer :jm_intValue_0)))
                (JR/invoke (JR/fget this :hashtable) :jm_put_2 l_integer @l_basicColor)))
            (JR/jreturn @l_basicColor)))))
(JR/signature 'BasicColorCacheFactory :jm_getAndOrCreate_1 "Ljava/lang/Integer;" 'jm_getAndOrCreate_1)



