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
;; package org.allbinary.data.tree.dom.document

(ns DomDocumentFileHelper (:require-macros [JR]))

(JR/register 'DomDocumentFileHelper nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'DomDocumentFileHelper)] (jinit_0 o) o))

    
(defn jm_createDocument_1 [p_xmlFile]
  (let [this nil l_xmlFile (volatile! p_xmlFile) l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (JR/scall 'DomDocumentHelper :jm_create_1 (JR/scall 'AbFileInputStream :jm_createFromAbFile_1 @l_xmlFile))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))))

    
(defn jm_save_2 [p_file p_document]
  (let [this nil l_file (volatile! p_file) l_document (volatile! p_document) l_dataOutputStream (volatile! nil) l_copyTransformerFactory (volatile! nil) l_copyTransformer (volatile! nil) l_domSource (volatile! nil) l_streamResult (volatile! nil) l_e (volatile! nil)]
        (vreset! l_dataOutputStream nil)
        (try (do
            (vreset! l_copyTransformerFactory (javax.xml.transform.TransformerFactory/newInstance))
            (vreset! l_copyTransformer (JR/invoke @l_copyTransformerFactory :jm_newTransformer_0))
            (vreset! l_domSource (JR/jvm-new javax.xml.transform.dom.DOMSource @l_document))
            (if (JR/invoke @l_file :jm_isFile_0)
                (do
                (JR/invoke @l_file :jm_delete_0)))
            (JR/invoke @l_file :jm_createNewFile_0)
            (vreset! l_dataOutputStream (JR/invoke (JR/scall 'DataOutputStreamFactory :jm_getInstance_0) :jm_getInstanceForAbFile_1 @l_file))
            (vreset! l_streamResult (JR/jvm-new javax.xml.transform.stream.StreamResult @l_dataOutputStream))
            (JR/invoke @l_copyTransformer :jm_transform_2 @l_domSource @l_streamResult)
            (JR/invoke @l_dataOutputStream :jm_flush_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))
            (finally
            (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_close_1 @l_dataOutputStream)))))



