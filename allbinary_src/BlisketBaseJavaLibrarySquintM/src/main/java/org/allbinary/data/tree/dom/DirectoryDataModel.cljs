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

(ns DirectoryDataModel (:require-macros [JR]))

(JR/register 'DirectoryDataModel nil '[DomNodeInterface TransformInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :fileBasicArrayList nil)
  (JR/fdefault this :transformDocumentInterface nil)
  (JR/fdefault this :NO_TYPE 0)
    (JR/fset this :NO_TYPE 0)
  this)

    
(defn jinit_1 [this p_file]
  (let [ l_file (volatile! p_file)]
    nil (jinitfields this)
        (JR/fset this :fileBasicArrayList (JR/invoke (JR/scall 'Directory :jm_getInstance_0) :jm_search_1 @l_file))
        (JR/fset this :transformDocumentInterface (JR/scall 'TransformDocumentFactory :jm_getInstance_0)))
  this)

(defn jnew_1 [p_file ]
  (let [o (JR/alloc 'DirectoryDataModel)] (jinit_1 o p_file) o))

    
(defn jm_getTypeId_0 [this]
  (let []
        (JR/fget this :NO_TYPE)))

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        nil))

    
(defn jm_setTransformDocumentInterface_1 [this p_transformDocumentInterface]
  (let [ l_transformDocumentInterface (volatile! p_transformDocumentInterface)]
        (JR/fset this :transformDocumentInterface @l_transformDocumentInterface)))
(JR/signature 'DirectoryDataModel :jm_setTransformDocumentInterface_1 "Lorg/allbinary/logic/visual/transform/data/TransformDocumentInterface;" 'jm_setTransformDocumentInterface_1)

    
(defn jm_getTransformDocumentInterface_0 [this]
  (let []
        (JR/fget this :transformDocumentInterface)))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_dirNode (volatile! nil) l_size (volatile! nil) l_nextFile (volatile! nil) l_fileNode (volatile! nil) l_index (volatile! nil)]
        (vreset! l_dirNode (JR/invoke @l_document :jm_createElement_1 "dir"))
        (vreset! l_size (JR/invoke (JR/fget this :fileBasicArrayList) :jm_size_0))
        (vreset! l_nextFile nil)
        (vreset! l_fileNode nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_nextFile (JR/invoke (JR/fget this :fileBasicArrayList) :jm_get_1 @l_index))
            (vreset! l_fileNode (JR/invoke (FileDomDataModel/jnew_1 @l_nextFile) :jm_toXmlNode_1 @l_document))
            (JR/invoke @l_dirNode :jm_appendChild_1 @l_fileNode)))
        @l_dirNode))
(JR/signature 'DirectoryDataModel :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_toXmlDoc_0 [this]
  (let []
        (JR/invoke (JR/invoke this :jm_getTransformDocumentInterface_0) :jm_getDoc_0)))

    
(defn jm_view_0 [this]
  (let [ l_node (volatile! nil)]
        (vreset! l_node (JR/invoke this :jm_toXmlNode_1 (JR/invoke (JR/invoke this :jm_getTransformDocumentInterface_0) :jm_getDoc_0)))
        (JR/invoke (JR/invoke (JR/invoke this :jm_getTransformDocumentInterface_0) :jm_getBaseNode_0) :jm_appendChild_1 @l_node)
        (JR/scall 'XmlDocumentHelper :jm_toString_1 (JR/invoke (JR/invoke this :jm_getTransformDocumentInterface_0) :jm_getDoc_0))))



