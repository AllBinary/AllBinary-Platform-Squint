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
;; package org.allbinary.data.tree.dom

(ns SimpleTransform (:require-macros [JR]))

(JR/register 'SimpleTransform nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :xsltFilePath nil)
  (JR/fdefault this :dataFilePath nil)
  this)

    
(defn jinit_2 [this p_xsltFilePath p_dataFilePath]
  (let [ l_xsltFilePath (volatile! p_xsltFilePath) l_dataFilePath (volatile! p_dataFilePath)]
    nil (jinitfields this)
        (JR/fset this :xsltFilePath @l_xsltFilePath)
        (JR/fset this :dataFilePath @l_dataFilePath))
  this)

(defn jnew_2 [p_xsltFilePath p_dataFilePath ]
  (let [o (JR/alloc 'SimpleTransform)] (jinit_2 o p_xsltFilePath p_dataFilePath) o))

    
(defn jm_transform_0 [this]
  (let [ l_inputStream (volatile! nil) l_document (volatile! nil) l_result (volatile! nil)]
        (vreset! l_inputStream (AbFileLocalInputStream/jnew_1 (JR/scall 'AbFile :jm_createAbFileFromAbPath_1 (JR/fget this :xsltFilePath))))
        (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_1 (AbFileLocalInputStream/jnew_1 (JR/scall 'AbFile :jm_createAbFileFromAbPath_1 (JR/fget this :dataFilePath)))))
        (vreset! l_result (JR/invoke (JR/scall 'XslHelper :jm_getInstance_0) :jm_translate_2 (JR/jvm-new javax.xml.transform.stream.StreamSource @l_inputStream) (JR/jvm-new javax.xml.transform.stream.StreamSource (JR/jvm-new java.io.StringBufferInputStream (JR/scall 'XmlDocumentHelper :jm_toString_1 @l_document)))))
        @l_result))



