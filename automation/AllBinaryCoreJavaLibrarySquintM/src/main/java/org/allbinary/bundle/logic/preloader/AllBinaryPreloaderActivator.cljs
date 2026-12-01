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
;; package org.allbinary.bundle.logic.preloader

(ns AllBinaryPreloaderActivator (:require-macros [JR]))

(JR/register 'AllBinaryPreloaderActivator nil '[BundleActivator])

(def jsv_context (atom nil))
(def jsv_CRYPT_REGISTRY_NAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_context [] (JR/ensure-init jclinit-state jclinit) @jsv_context)
(defn jstatic_set_context [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_context v))
(defn jstatic_CRYPT_REGISTRY_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_CRYPT_REGISTRY_NAME)
(defn jstatic_set_CRYPT_REGISTRY_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CRYPT_REGISTRY_NAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_CRYPT_REGISTRY_NAME "bundle.abcs.logic.system.loader.CryptService")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AllBinaryPreloaderActivator)] (jinit_0 o) o))

    
(defn jm_getBundleContext_0 []
  (let [this nil]
        (AllBinaryPreloaderActivator/jstatic_context)))

    
(defn jm_start_1 [this p_context]
  (let [ l_context (volatile! p_context) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "start")
            (AllBinaryPreloaderActivator/jstatic_set_context @l_context)
            (JR/invoke this :jm_registerAsService_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "start" @l_e)
            (JR/jthrow @l_e)) :else (throw jt)))))))
(JR/signature 'AllBinaryPreloaderActivator :jm_start_1 "Lorg/osgi/framework/BundleContext;" 'jm_start_1)

    
(defn jm_registerAsService_0 [this]
  (let [ l_properties (volatile! nil) l_serviceRegistration (volatile! nil) l_serviceReference (volatile! nil)]
        (vreset! l_properties (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashtable_0))
        (vreset! l_serviceRegistration (JR/invoke (AllBinaryPreloaderActivator/jstatic_context) :jm_registerService_3 (AllBinaryPreloaderActivator/jstatic_CRYPT_REGISTRY_NAME) (CryptServiceFactory/jnew_0) @l_properties))
        (vreset! l_serviceReference (JR/invoke @l_serviceRegistration :jm_getReference_0))
        (vreset! l_serviceReference (JR/invoke (AllBinaryPreloaderActivator/jstatic_context) :jm_getServiceReference_1 (AllBinaryPreloaderActivator/jstatic_CRYPT_REGISTRY_NAME)))
        (if (nil? @l_serviceReference)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "No Such Service Reference"))))))

    
(defn jm_stop_1 [this p_context]
  (let [ l_context (volatile! p_context)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "stop")))
(JR/signature 'AllBinaryPreloaderActivator :jm_stop_1 "Lorg/osgi/framework/BundleContext;" 'jm_stop_1)



