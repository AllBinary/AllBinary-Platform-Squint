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

(ns TransformInfoHttpSearch (:require-macros [JR]))

(JR/register 'TransformInfoHttpSearch 'TransformInfoHttp '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_searchRequest]
  (let [ l_searchRequest p_searchRequest l_dataFileName (volatile! nil)]
        (TransformInfoHttp/jinit_2 this (JR/invoke l_searchRequest :jm_getPropertiesHashMap_0) (JR/invoke l_searchRequest :jm_getPageContext_0)) (jinitfields this)
        (if (some? (JR/invoke (JR/invoke l_searchRequest :jm_getStoreFront_0) :jm_getName_0))
            (do
            (JR/invoke this :jm_setStoreName_1 (JR/invoke (JR/invoke l_searchRequest :jm_getStoreFront_0) :jm_getName_0)))
            (do
            (JR/invoke this :jm_setStoreName_1 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))))
        (vreset! l_dataFileName (JR/invoke l_searchRequest :jm_getXslFile_0))
        (JR/invoke this :jm_setTemplateFile_1 @l_dataFileName))
  this)

(defn jnew_1 [p_searchRequest ]
  (let [o (JR/alloc 'TransformInfoHttpSearch)] (jinit_1 o p_searchRequest) o))

    
(defn jm_getPath_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getMainPath_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :XSLPATH))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getStoreName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_getTemplateFilePath_0 [this]
  (let []
        (AbPath/jnew_2 (TransformInfoHttpSearch/jm_getPath_0 this) (JR/invoke this :jm_getTemplateFile_0))))

    
(defn jm_getObjectConfigFilePath_0 [this]
  (let []
        (AbPath/jnew_2 (TransformInfoHttpSearch/jm_getPath_0 this) (JR/invoke this :jm_getObjectConfigFile_0))))

    
(defn jm_getDataFilePath_0 [this]
  (let []
        (AbPath/jnew_2 (TransformInfoHttpSearch/jm_getPath_0 this) (JR/invoke this :jm_getDataFile_0))))



