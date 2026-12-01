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
;; package org.allbinary.logic.control.search

(ns TableSearchRequest (:require-macros [JR]))

(JR/register 'TableSearchRequest nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :xslFile nil)
  (JR/fdefault this :pageName nil)
  (JR/fdefault this :contentType nil)
  (JR/fdefault this :keywords nil)
  (JR/fdefault this :searchParams nil)
  this)

    
(defn jinit_4 [this p_keywords p_searchParams p_xslFile p_contentType]
  (let [ l_keywords (volatile! p_keywords) l_searchParams (volatile! p_searchParams) l_xslFile (volatile! p_xslFile) l_contentType (volatile! p_contentType)]
    nil (jinitfields this)
        (JR/fset this :keywords @l_keywords)
        (JR/fset this :searchParams @l_searchParams)
        (JR/fset this :xslFile @l_xslFile)
        (JR/fset this :pageName (JR/fget this :pageName))
        (JR/fset this :contentType @l_contentType))
  this)

(defn jnew_4 [p_keywords p_searchParams p_xslFile p_contentType ]
  (let [o (JR/alloc 'TableSearchRequest)] (jinit_4 o p_keywords p_searchParams p_xslFile p_contentType) o))

    
(defn jm_setKeywords_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :keywords @l_value)))
(JR/signature 'TableSearchRequest :jm_setKeywords_1 "Ljava/lang/String;" 'jm_setKeywords_1)

    
(defn jm_setParams_1 [this p_searchParams]
  (let [ l_searchParams (volatile! p_searchParams)]
        (JR/fset this :searchParams @l_searchParams)))
(JR/signature 'TableSearchRequest :jm_setParams_1 "Lorg/allbinary/logic/control/search/SearchParams;" 'jm_setParams_1)

    
(defn jm_setXslFile_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :xslFile @l_value)))
(JR/signature 'TableSearchRequest :jm_setXslFile_1 "Ljava/lang/String;" 'jm_setXslFile_1)

    
(defn jm_setFileBaseName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :pageName @l_value)))
(JR/signature 'TableSearchRequest :jm_setFileBaseName_1 "Ljava/lang/String;" 'jm_setFileBaseName_1)

    
(defn jm_setContentType_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :contentType @l_value)))
(JR/signature 'TableSearchRequest :jm_setContentType_1 "Ljava/lang/String;" 'jm_setContentType_1)

    
(defn jm_getKeywords_0 [this]
  (let []
        (JR/fget this :keywords)))

    
(defn jm_getParams_0 [this]
  (let []
        (JR/fget this :searchParams)))

    
(defn jm_getXslFile_0 [this]
  (let [ l_path (volatile! nil)]
        (vreset! l_path (str (JR/s (str (JR/s (JR/scall 'URLGLOBALS :jm_getMainPath_0)) (JR/s (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :XSLPATH)))) (JR/s (JR/fget this :xslFile))))
        @l_path))

    
(defn jm_getFileBaseName_0 [this]
  (let []
        (JR/fget this :pageName)))

    
(defn jm_getContentType_0 [this]
  (let []
        (JR/fget this :contentType)))

    
(defn jm_getFileBaseNameNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'SearchData "FILENAME") (JR/invoke this :jm_getFileBaseName_0))))
(JR/signature 'TableSearchRequest :jm_getFileBaseNameNode_1 "Lorg/w3c/dom/Document;" 'jm_getFileBaseNameNode_1)



