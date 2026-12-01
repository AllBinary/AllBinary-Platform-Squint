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

(ns ColorCacheFactory (:require-macros [JR]))

(JR/register 'ColorCacheFactory nil '[])

(def jsv_cacheInterface (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_cacheInterface [] (JR/ensure-init jclinit-state jclinit) @jsv_cacheInterface)
(defn jstatic_set_cacheInterface [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_cacheInterface v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_cacheInterface nil)
    (let [ l_logUtil (volatile! nil) l_commonStrings (volatile! nil) l_STATIC_BLOCK (volatile! nil) l_e (volatile! nil)]
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (vreset! l_STATIC_BLOCK "Static Block")
        (try (do
            (JR/invoke @l_logUtil :jm_putF_3 (JR/fget @l_commonStrings :START) (JR/class-literal 'ColorCacheFactory) @l_STATIC_BLOCK)
            (ColorCacheFactory/jstatic_set_cacheInterface (JR/scall 'AutomaticCacheInterfaceFactory :jm_getInstance_3 (ColorCacheableFactory/jnew_0) (JR/fget (JR/scall 'CacheTypeFactory :jm_getInstance_0) :CACHE) (JR/fget (JR/scall 'CachePolicyFactory :jm_getInstance_0) :THIRTY_MINUTES_TEN_THOUSAND_MAX)))
            (JR/invoke @l_logUtil :jm_putF_3 (JR/fget @l_commonStrings :END) (JR/class-literal 'ColorCacheFactory) @l_STATIC_BLOCK))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) (JR/class-literal 'ColorCacheFactory) @l_STATIC_BLOCK @l_e)) :else (throw jt))))))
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
  (let [o (JR/alloc 'ColorCacheFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ColorCacheFactory/jstatic_cacheInterface)))



