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
;; package org.allbinary.osgi.service

(ns InputAutomationServiceConsumer (:require-macros [JR]))

(JR/register 'InputAutomationServiceConsumer nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :osgiServiceUtil nil)
  (JR/fdefault this :registryName nil)
  (JR/fdefault this :bundleContext nil)
  (JR/fdefault this :osgiServiceVisitorInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :osgiServiceUtil (JR/scall 'OSGIServiceUtil :jm_getInstance_0))
  this)

    
(defn jinit_3 [this p_registryName p_bundleContext p_osgiServiceVisitorInterface]
  (let [ l_registryName (volatile! p_registryName) l_bundleContext (volatile! p_bundleContext) l_osgiServiceVisitorInterface (volatile! p_osgiServiceVisitorInterface)]
    nil (jinitfields this)
        (JR/invoke this :jm_setRegistryName_1 @l_registryName)
        (JR/invoke this :jm_setBundleContext_1 @l_bundleContext)
        (JR/invoke this :jm_setOsgiServiceVisitorInterface_1 @l_osgiServiceVisitorInterface))
  this)

(defn jnew_3 [p_registryName p_bundleContext p_osgiServiceVisitorInterface ]
  (let [o (JR/alloc 'InputAutomationServiceConsumer)] (jinit_3 o p_registryName p_bundleContext p_osgiServiceVisitorInterface) o))

    
(defn jm_process_0 [this]
  (let [ l_vector (volatile! nil) l_size (volatile! nil) l_osgiServiceInterface (volatile! nil) l_index (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :PROCESS))
        (vreset! l_vector (JR/invoke (JR/fget this :osgiServiceUtil) :jm_getServicesObjectVector_2 (JR/invoke this :jm_getBundleContext_0) (JR/invoke this :jm_getServiceReferences_0)))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s "Processing ") (JR/s (JR/invoke @l_vector :jm_size_0)))) (JR/s " Services")) this (JR/fget (JR/fget this :commonStrings) :PROCESS))
        (vreset! l_size (JR/invoke @l_vector :jm_size_0))
        (vreset! l_osgiServiceInterface nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_osgiServiceInterface (JR/invoke @l_vector :jm_get_1 @l_index))
            (if (not (JR/invoke (JR/invoke this :jm_getOsgiServiceVisitorInterface_0) :jm_visit_1 @l_osgiServiceInterface))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Unable to process service: ") (JR/s @l_osgiServiceInterface))))))))))

    
(defn jm_getServiceReferences_0 [this]
  (let []
        (JR/invoke (JR/invoke this :jm_getBundleContext_0) :jm_getServiceReferences_2 (JR/invoke this :jm_getRegistryName_0) nil)))

    
(defn jm_getBundleContext_0 [this]
  (let []
        (JR/fget this :bundleContext)))

    
(defn jm_setBundleContext_1 [this p_aBundleContext]
  (let [ l_aBundleContext (volatile! p_aBundleContext)]
        (JR/fset this :bundleContext @l_aBundleContext)))
(JR/signature 'InputAutomationServiceConsumer :jm_setBundleContext_1 "Lorg/osgi/framework/BundleContext;" 'jm_setBundleContext_1)

    
(defn jm_getRegistryName_0 [this]
  (let []
        (JR/fget this :registryName)))

    
(defn jm_setRegistryName_1 [this p_registryName]
  (let [ l_registryName (volatile! p_registryName)]
        (JR/fset this :registryName @l_registryName)))
(JR/signature 'InputAutomationServiceConsumer :jm_setRegistryName_1 "Ljava/lang/String;" 'jm_setRegistryName_1)

    
(defn jm_getOsgiServiceVisitorInterface_0 [this]
  (let []
        (JR/fget this :osgiServiceVisitorInterface)))

    
(defn jm_setOsgiServiceVisitorInterface_1 [this p_osgiServiceVisitorInterface]
  (let [ l_osgiServiceVisitorInterface (volatile! p_osgiServiceVisitorInterface)]
        (JR/fset this :osgiServiceVisitorInterface @l_osgiServiceVisitorInterface)))
(JR/signature 'InputAutomationServiceConsumer :jm_setOsgiServiceVisitorInterface_1 "Lorg/allbinary/osgi/OSGIServiceVisitorInterface;" 'jm_setOsgiServiceVisitorInterface_1)



