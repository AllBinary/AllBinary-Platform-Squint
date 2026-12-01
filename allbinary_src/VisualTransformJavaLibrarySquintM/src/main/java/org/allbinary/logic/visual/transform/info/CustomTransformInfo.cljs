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

(ns CustomTransformInfo (:require-macros [JR]))

(JR/register 'CustomTransformInfo 'TransformInfo '[TransformInfoInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_8 [this p_outputTypeName p_inputOutputTypeName p_inputOutputTypeFile p_name p_objectFileName p_objectConfigFileName p_templateFileName p_dataFileName]
  (let [ l_outputTypeName (volatile! p_outputTypeName) l_inputOutputTypeName (volatile! p_inputOutputTypeName) l_inputOutputTypeFile (volatile! p_inputOutputTypeFile) l_name (volatile! p_name) l_objectFileName (volatile! p_objectFileName) l_objectConfigFileName (volatile! p_objectConfigFileName) l_templateFileName (volatile! p_templateFileName) l_dataFileName (volatile! p_dataFileName)]
    (TransformInfo/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_8 [p_outputTypeName p_inputOutputTypeName p_inputOutputTypeFile p_name p_objectFileName p_objectConfigFileName p_templateFileName p_dataFileName ]
  (let [o (JR/alloc 'CustomTransformInfo)] (jinit_8 o p_outputTypeName p_inputOutputTypeName p_inputOutputTypeFile p_name p_objectFileName p_objectConfigFileName p_templateFileName p_dataFileName) o))



