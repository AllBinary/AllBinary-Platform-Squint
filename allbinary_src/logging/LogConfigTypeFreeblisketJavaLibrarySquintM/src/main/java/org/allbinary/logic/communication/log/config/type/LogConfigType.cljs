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
;; package org.allbinary.logic.communication.log.config.type

(ns LogConfigType (:require-macros [JR]))

(JR/register 'LogConfigType nil '[])

(def jsv_availableLogConfigTypes (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_availableLogConfigTypes [] (JR/ensure-init jclinit-state jclinit) @jsv_availableLogConfigTypes)
(defn jstatic_set_availableLogConfigTypes [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_availableLogConfigTypes v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_availableLogConfigTypes (BasicArrayListD/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :name nil)
  (JR/fdefault this :description nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_name p_description]
  (let [ l_name (volatile! p_name) l_description (volatile! p_description)]
    nil (jinitfields this)
        (JR/fset this :name @l_name)
        (JR/fset this :description @l_description)
        (JR/invoke (LogConfigType/jstatic_availableLogConfigTypes) :jm_add_1 this))
  this)

(defn jnew_2 [p_name p_description ]
  (let [o (JR/alloc 'LogConfigType)] (jinit_2 o p_name p_description) o))

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_getDescription_0 [this]
  (let []
        (JR/fget this :description)))

    
(defn jm_setName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :name @l_value)))
(JR/signature 'LogConfigType :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_setDescription_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :description @l_value)))
(JR/signature 'LogConfigType :jm_setDescription_1 "Ljava/lang/String;" 'jm_setDescription_1)



