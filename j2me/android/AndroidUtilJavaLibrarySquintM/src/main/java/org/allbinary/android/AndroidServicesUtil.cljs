;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2019 AllBinary 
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
;; package org.allbinary.android

(ns AndroidServicesUtil (:require-macros [JR]))

(JR/register 'AndroidServicesUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (AndroidServicesUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :resourceUtil nil)
  (JR/fdefault this :SERVICE_LIMIT_MAX 0)
  (JR/fdefault this :IS_SERVICE_RUNNING nil)
  (JR/fdefault this :SERVICE_NOT_FOUND_RUNNING nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :resourceUtil (JR/scall 'ResourceUtil :jm_getInstance_0))
    (JR/fset this :SERVICE_LIMIT_MAX 1000)
    (JR/fset this :IS_SERVICE_RUNNING "isServiceRunning")
    (JR/fset this :SERVICE_NOT_FOUND_RUNNING "Service not found Running: ")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AndroidServicesUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AndroidServicesUtil/jstatic_instance)))

    
(defn jm_isServiceRunning_1 [this p_name]
  (let [ l_name (volatile! p_name) l_activityManager (volatile! nil) l_runningServicesList (volatile! nil) l_runningServiceInfo (volatile! nil) l_serviceComponent (volatile! nil) l_serviceName (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_activityManager (JR/invoke (JR/invoke (JR/fget this :resourceUtil) :jm_getContext_0) :jm_getSystemService_1 (JR/sget 'Context "ACTIVITY_SERVICE")))
        (vreset! l_runningServicesList (JR/invoke @l_activityManager :jm_getRunningServices_1 (JR/fget this :SERVICE_LIMIT_MAX)))
        (vreset! l_runningServiceInfo nil)
        (vreset! l_serviceComponent nil)
        (vreset! l_serviceName nil)
        (vreset! l_size (JR/invoke @l_runningServicesList :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_runningServiceInfo (JR/invoke @l_runningServicesList :jm_get_1 @l_index))
            (vreset! l_serviceComponent (JR/fget @l_runningServiceInfo :service))
            (vreset! l_serviceName (JR/to-string-of @l_serviceComponent))
            (if (>= (JR/invoke @l_serviceName :jm_indexOf_1 @l_name) 0)
                (do
                (JR/jreturn true)))))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :SERVICE_NOT_FOUND_RUNNING)) (JR/s @l_name)) this (JR/fget this :IS_SERVICE_RUNNING))
        false)))
(JR/signature 'AndroidServicesUtil :jm_isServiceRunning_1 "Ljava/lang/String;" 'jm_isServiceRunning_1)



