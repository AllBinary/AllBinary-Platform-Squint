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
;; package org.allbinary.input.automation.module.generic.configuration.profile

(ns SavedCaptureGenericProfileDataWorkerType (:require-macros [JR]))

(JR/register 'SavedCaptureGenericProfileDataWorkerType 'GenericProfileDataWorkerType '[])

(def jsv_SAVED_CAPTURE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_SAVED_CAPTURE [] (JR/ensure-init jclinit-state jclinit) @jsv_SAVED_CAPTURE)
(defn jstatic_set_SAVED_CAPTURE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SAVED_CAPTURE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_SAVED_CAPTURE (SavedCaptureGenericProfileDataWorkerType/jnew_3 (str (JR/s "Saved ") (JR/s (JR/invoke (JR/sget 'InputImageType "CAPTURE") :jm_getName_0))) "c:\\share\\captures\\2\\" 100))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :path nil)
  (JR/fdefault this :lastFrame 0)
  this)

    
(defn jinit_3 [this p_name p_path p_lastFrame]
  (let [ l_name (volatile! p_name) l_path (volatile! p_path) l_lastFrame (volatile! p_lastFrame)]
        (GenericProfileDataWorkerType/jinit_1 this @l_name) (jinitfields this)
        (JR/invoke this :jm_setPath_1 @l_path)
        (JR/invoke this :jm_setLastFrame_1 @l_lastFrame))
  this)

(defn jnew_3 [p_name p_path p_lastFrame ]
  (let [o (JR/alloc 'SavedCaptureGenericProfileDataWorkerType)] (jinit_3 o p_name p_path p_lastFrame) o))

    
(defn jm_getPath_0 [this]
  (let []
        (JR/fget this :path)))

    
(defn jm_setPath_1 [this p_path]
  (let [ l_path (volatile! p_path)]
        (JR/fset this :path @l_path)))
(JR/signature 'SavedCaptureGenericProfileDataWorkerType :jm_setPath_1 "Ljava/lang/String;" 'jm_setPath_1)

    
(defn jm_getLastFrame_0 [this]
  (let []
        (JR/fget this :lastFrame)))

    
(defn jm_setLastFrame_1 [this p_lastFrame]
  (let [ l_lastFrame (volatile! p_lastFrame)]
        (JR/fset this :lastFrame @l_lastFrame)))
(JR/signature 'SavedCaptureGenericProfileDataWorkerType :jm_setLastFrame_1 "I" 'jm_setLastFrame_1)



