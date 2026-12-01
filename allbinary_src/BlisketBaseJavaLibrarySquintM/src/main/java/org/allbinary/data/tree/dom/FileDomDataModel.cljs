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

(ns FileDomDataModel (:require-macros [JR]))

(JR/register 'FileDomDataModel nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :file nil)
  this)

    
(defn jinit_1 [this p_file]
  (let [ l_file (volatile! p_file)]
    nil (jinitfields this)
        (JR/fset this :file @l_file))
  this)

(defn jnew_1 [p_file ]
  (let [o (JR/alloc 'FileDomDataModel)] (jinit_1 o p_file) o))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_tableMappingInterface (volatile! nil) l_hashMap (volatile! nil)]
        (vreset! l_tableMappingInterface (FileTableMapping/jnew_1 (JR/fget this :file)))
        (vreset! l_hashMap (JR/invoke @l_tableMappingInterface :jm_toHashMap_0))
        (JR/scall 'ModDomHelper :jm_createNodeWithValueNodes_3 @l_document "file" @l_hashMap)))
(JR/signature 'FileDomDataModel :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



