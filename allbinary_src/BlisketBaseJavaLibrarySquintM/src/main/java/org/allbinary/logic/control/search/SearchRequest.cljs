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

(ns SearchRequest (:require-macros [JR]))

(JR/register 'SearchRequest 'AbContext '[])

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
  (JR/fdefault this :searchParams nil)
  (JR/fdefault this :storeFront nil)
  this)

    
(defn jinit_6 [this p_storeFront p_searchParams p_xslFile p_contentType p_propertiesHashMap p_pageContext]
  (let [ l_storeFront (volatile! p_storeFront) l_searchParams (volatile! p_searchParams) l_xslFile (volatile! p_xslFile) l_contentType (volatile! p_contentType) l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext)]
        (AbContext/jinit_2 this @l_propertiesHashMap @l_pageContext) (jinitfields this)
        (JR/fset this :storeFront @l_storeFront)
        (JR/fset this :searchParams @l_searchParams)
        (JR/fset this :xslFile @l_xslFile)
        (JR/fset this :pageName (JR/fget this :pageName))
        (JR/fset this :contentType @l_contentType))
  this)

(defn jnew_6 [p_storeFront p_searchParams p_xslFile p_contentType p_propertiesHashMap p_pageContext ]
  (let [o (JR/alloc 'SearchRequest)] (jinit_6 o p_storeFront p_searchParams p_xslFile p_contentType p_propertiesHashMap p_pageContext) o))

    
(defn jm_setStoreFront_1 [this p_storeFront]
  (let [ l_storeFront (volatile! p_storeFront)]
        (JR/fset this :storeFront @l_storeFront)))
(JR/signature 'SearchRequest :jm_setStoreFront_1 "Lorg/allbinary/business/context/modules/storefront/StoreFrontInterface;" 'jm_setStoreFront_1)

    
(defn jm_setParams_1 [this p_searchParams]
  (let [ l_searchParams (volatile! p_searchParams)]
        (JR/fset this :searchParams @l_searchParams)))
(JR/signature 'SearchRequest :jm_setParams_1 "Lorg/allbinary/logic/control/search/SearchParams;" 'jm_setParams_1)

    
(defn jm_setXslFile_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :xslFile @l_value)))
(JR/signature 'SearchRequest :jm_setXslFile_1 "Ljava/lang/String;" 'jm_setXslFile_1)

    
(defn jm_setFileBaseName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :pageName @l_value)))
(JR/signature 'SearchRequest :jm_setFileBaseName_1 "Ljava/lang/String;" 'jm_setFileBaseName_1)

    
(defn jm_setContentType_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :contentType @l_value)))
(JR/signature 'SearchRequest :jm_setContentType_1 "Ljava/lang/String;" 'jm_setContentType_1)

    
(defn jm_getStoreFront_0 [this]
  (let []
        (JR/fget this :storeFront)))

    
(defn jm_getParams_0 [this]
  (let []
        (JR/fget this :searchParams)))

    
(defn jm_getXslFile_0 [this]
  (let []
        (JR/fget this :xslFile)))

    
(defn jm_getFileBaseName_0 [this]
  (let []
        (JR/fget this :pageName)))

    
(defn jm_getContentType_0 [this]
  (let []
        (JR/fget this :contentType)))

    
(defn jm_getFileBaseNameNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'SearchData "FILENAME") (JR/invoke this :jm_getFileBaseName_0))))
(JR/signature 'SearchRequest :jm_getFileBaseNameNode_1 "Lorg/w3c/dom/Document;" 'jm_getFileBaseNameNode_1)



