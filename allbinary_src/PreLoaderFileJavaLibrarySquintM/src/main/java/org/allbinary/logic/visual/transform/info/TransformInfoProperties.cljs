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
;; package org.allbinary.logic.visual.transform.info

(ns TransformInfoProperties (:require-macros [JR]))

(JR/register 'TransformInfoProperties nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :name nil)
  (JR/fdefault this :label nil)
  (JR/fdefault this :description nil)
  (JR/fdefault this :objectFileName nil)
  (JR/fdefault this :objectConfigFileName nil)
  (JR/fdefault this :templateFileName nil)
  this)

    
(defn jinit_6 [this p_name p_label p_description p_objectFileName p_objectConfigFileName p_templateFileName]
  (let [ l_name (volatile! p_name) l_label (volatile! p_label) l_description (volatile! p_description) l_objectFileName (volatile! p_objectFileName) l_objectConfigFileName (volatile! p_objectConfigFileName) l_templateFileName (volatile! p_templateFileName)]
    nil (jinitfields this)
        (JR/fset this :name @l_name)
        (JR/fset this :label @l_label)
        (JR/fset this :description @l_description)
        (JR/fset this :objectFileName @l_objectFileName)
        (JR/fset this :templateFileName @l_templateFileName)
        (JR/fset this :objectConfigFileName @l_objectConfigFileName))
  this)

(defn jnew_6 [p_name p_label p_description p_objectFileName p_objectConfigFileName p_templateFileName ]
  (let [o (JR/alloc 'TransformInfoProperties)] (jinit_6 o p_name p_label p_description p_objectFileName p_objectConfigFileName p_templateFileName) o))

    
(defn jm_setName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :name @l_value)))
(JR/signature 'TransformInfoProperties :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_setDescription_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :description @l_value)))
(JR/signature 'TransformInfoProperties :jm_setDescription_1 "Ljava/lang/String;" 'jm_setDescription_1)

    
(defn jm_setViewFile_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :objectFileName @l_value)))
(JR/signature 'TransformInfoProperties :jm_setViewFile_1 "Ljava/lang/String;" 'jm_setViewFile_1)

    
(defn jm_setTemplateFile_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :templateFileName @l_value)))
(JR/signature 'TransformInfoProperties :jm_setTemplateFile_1 "Ljava/lang/String;" 'jm_setTemplateFile_1)

    
(defn jm_setObjectConfigFile_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :objectConfigFileName @l_value)))
(JR/signature 'TransformInfoProperties :jm_setObjectConfigFile_1 "Ljava/lang/String;" 'jm_setObjectConfigFile_1)

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_getLabel_0 [this]
  (let []
        (JR/fget this :label)))

    
(defn jm_getDescription_0 [this]
  (let []
        (JR/fget this :description)))

    
(defn jm_getViewFile_0 [this]
  (let []
        (JR/fget this :objectFileName)))

    
(defn jm_getTemplateFile_0 [this]
  (let []
        (JR/fget this :templateFileName)))

    
(defn jm_getObjectConfigFile_0 [this]
  (let []
        (JR/fget this :objectConfigFileName)))



