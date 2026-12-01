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

(ns OSGIServiceUtil (:require-macros [JR]))

(JR/register 'OSGIServiceUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (OSGIServiceUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (OSGIServiceUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'OSGIServiceUtil)] (jinit_0 o) o))

    
(defn jm_getServicesObjectVector_2 [this p_bundleContext p_serviceReferences]
  (let [ l_bundleContext (volatile! p_bundleContext) l_serviceReferences (volatile! p_serviceReferences) l_vector (volatile! nil) l_size (volatile! nil) l_serviceReference (volatile! nil) l_osgiServiceInterface (volatile! nil) l_index (volatile! nil)]
        (vreset! l_vector (BasicArrayListD/jnew_0))
        (if (some? @l_serviceReferences)
            (do
            (vreset! l_size (JR/alen @l_serviceReferences))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Service References: ") (JR/s @l_size)) this "getServicesObjectVector")
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_serviceReference (JR/aget* @l_serviceReferences @l_index))
                (if (some? @l_serviceReference)
                    (do
                    (vreset! l_osgiServiceInterface (JR/invoke @l_bundleContext :jm_getService_1 @l_serviceReference))
                    (if (nil? @l_osgiServiceInterface)
                        (do
                        (JR/jthrow (JR/jvm-new java.lang.Exception "No Service For Reference"))))
                    (JR/invoke @l_vector :jm_add_1 @l_osgiServiceInterface)))))))
        @l_vector))
(JR/signature 'OSGIServiceUtil :jm_getServicesObjectVector_2 "Lorg/osgi/framework/BundleContext;[Lorg/osgi/framework/ServiceReference;" 'jm_getServicesObjectVector_2)



