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
;; package org.allbinary.media.image.cache

(ns BufferedImagePoolSingleton (:require-macros [JR]))

(JR/register 'BufferedImagePoolSingleton nil '[])

(def jsv_poolInterface (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_poolInterface [] (JR/ensure-init jclinit-state jclinit) @jsv_poolInterface)
(defn jstatic_set_poolInterface [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_poolInterface v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_poolInterface nil)
    (let [ l_logUtil (volatile! nil) l_commonStrings (volatile! nil) l_STATIC_BLOCK (volatile! nil) l_instance (volatile! nil) l_e (volatile! nil)]
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (vreset! l_STATIC_BLOCK "Static Block")
        (vreset! l_instance "BufferedImagePoolSingleton")
        (try (do
            (JR/invoke @l_logUtil :jm_putF_3 (JR/fget @l_commonStrings :START) @l_instance @l_STATIC_BLOCK)
            (BufferedImagePoolSingleton/jstatic_set_poolInterface (JR/scall 'PoolInterfaceFactory :jm_getInstance_3 (BufferedImageCacheableFactory/jnew_0) (JR/fget (JR/scall 'PoolTypeFactory :jm_getInstance_0) :VECTOR_POOL) (JR/fget (JR/scall 'CachePolicyFactory :jm_getInstance_0) :MAX_TIME_THOUSAND_MAX)))
            (JR/invoke @l_logUtil :jm_putF_3 (JR/fget @l_commonStrings :END) @l_instance @l_STATIC_BLOCK))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) @l_instance @l_STATIC_BLOCK @l_e)) :else (throw jt))))))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'BufferedImagePoolSingleton)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (BufferedImagePoolSingleton/jstatic_poolInterface)))



