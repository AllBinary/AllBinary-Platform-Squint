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
;; package org.allbinary.osgi

(ns OSGIActivatorUtil (:require-macros [JR]))

(JR/register 'OSGIActivatorUtil nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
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
  (let [o (JR/alloc 'OSGIActivatorUtil)] (jinit_0 o) o))

    
(defn jm_registerAsService_3 [p_bundleContext p_anyType p_serviceName]
  (let [this nil l_bundleContext (volatile! p_bundleContext) l_anyType (volatile! p_anyType) l_serviceName (volatile! p_serviceName)]
        (OSGIActivatorUtil/jm_registerAsService_4 @l_bundleContext @l_anyType @l_serviceName (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashtable_0))))

    
(defn jm_registerAsService_4 [p_bundleContext p_anyType p_serviceName p_properties]
  (let [this nil l_bundleContext (volatile! p_bundleContext) l_anyType (volatile! p_anyType) l_serviceName (volatile! p_serviceName) l_properties (volatile! p_properties) l_serviceRegistration (volatile! nil) l_serviceReference (volatile! nil)]
        (vreset! l_serviceRegistration (JR/invoke @l_bundleContext :jm_registerService_3 @l_serviceName @l_anyType @l_properties))
        (vreset! l_serviceReference (JR/invoke @l_serviceRegistration :jm_getReference_0))
        (vreset! l_serviceReference (JR/invoke @l_bundleContext :jm_getServiceReference_1 @l_serviceName))
        (if (JR/eq @l_serviceReference (JR/fget (JR/scall 'NullServiceReferenceFactory :jm_getInstance_0) :NULL_SERVICE_REFERENCE))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "No Such Service Reference"))))))



