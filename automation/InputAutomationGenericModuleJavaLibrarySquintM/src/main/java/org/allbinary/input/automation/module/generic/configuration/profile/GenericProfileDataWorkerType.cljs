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

(ns GenericProfileDataWorkerType (:require-macros [JR]))

(JR/register 'GenericProfileDataWorkerType nil '[GenericProfileDataWorkerTypeInterface])

(def jsv_hashMap (atom nil))
(def jsv_SAVED_CAPTURE (atom nil))
(def jsv_SCREEN_CAPTURE (atom nil))
(def jsv_COMPARISON (atom nil))
(def jsv_MOTION (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_hashMap [] (JR/ensure-init jclinit-state jclinit) @jsv_hashMap)
(defn jstatic_set_hashMap [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_hashMap v))
(defn jstatic_SAVED_CAPTURE [] (JR/ensure-init jclinit-state jclinit) @jsv_SAVED_CAPTURE)
(defn jstatic_set_SAVED_CAPTURE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SAVED_CAPTURE v))
(defn jstatic_SCREEN_CAPTURE [] (JR/ensure-init jclinit-state jclinit) @jsv_SCREEN_CAPTURE)
(defn jstatic_set_SCREEN_CAPTURE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SCREEN_CAPTURE v))
(defn jstatic_COMPARISON [] (JR/ensure-init jclinit-state jclinit) @jsv_COMPARISON)
(defn jstatic_set_COMPARISON [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_COMPARISON v))
(defn jstatic_MOTION [] (JR/ensure-init jclinit-state jclinit) @jsv_MOTION)
(defn jstatic_set_MOTION [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MOTION v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
    (reset! jsv_SAVED_CAPTURE (JR/sget 'SavedCaptureGenericProfileDataWorkerType "SAVED_CAPTURE"))
    (reset! jsv_SCREEN_CAPTURE (GenericProfileDataWorkerType/jnew_1 (str (JR/s "Screen ") (JR/s (JR/invoke (JR/sget 'InputImageType "CAPTURE") :jm_getName_0)))))
    (reset! jsv_COMPARISON (GenericProfileDataWorkerType/jnew_1 (JR/invoke (JR/sget 'InputImageType "COMPARISON") :jm_getName_0)))
    (reset! jsv_MOTION (GenericProfileDataWorkerType/jnew_1 (JR/invoke (JR/sget 'InputImageType "MOTION") :jm_getName_0)))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :name nil)
  this)

    
(defn jinit_1 [this p_name]
  (let [ l_name (volatile! p_name)]
    nil (jinitfields this)
        (JR/invoke this :jm_setName_1 @l_name)
        (JR/invoke (GenericProfileDataWorkerType/jstatic_hashMap) :jm_put_2 (JR/invoke this :jm_getName_0) this))
  this)

(defn jnew_1 [p_name ]
  (let [o (JR/alloc 'GenericProfileDataWorkerType)] (jinit_1 o p_name) o))

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_setName_1 [this p_name]
  (let [ l_name (volatile! p_name)]
        (JR/fset this :name @l_name)))
(JR/signature 'GenericProfileDataWorkerType :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil)]
        (vreset! l_node (JR/scall 'ModDomHelper :jm_createTextNode_3 @l_document (JR/sget 'GenericProfileDataWorkerData "NAME") (JR/fget this :name)))
        @l_node))
(JR/signature 'GenericProfileDataWorkerType :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_toString_0 [this]
  (let []
        (str (JR/s "GenericProfileDataWorkerType: ") (JR/s (JR/invoke this :jm_getName_0)))))

    
(defn jm_getInstance_1 [p_node]
  (let [this nil l_node (volatile! p_node) l_name (volatile! nil)]
        (vreset! l_name (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_node))
        (JR/invoke (GenericProfileDataWorkerType/jstatic_hashMap) :jm_get_1 @l_name)))



