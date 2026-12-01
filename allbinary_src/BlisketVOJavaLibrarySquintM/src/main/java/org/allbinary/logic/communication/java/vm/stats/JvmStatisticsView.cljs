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
;; package org.allbinary.logic.communication.java.vm.stats

(ns JvmStatisticsView (:require-macros [JR]))

(JR/register 'JvmStatisticsView 'JvmStatisticsMapping '[DomNodeInterface])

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
        (JvmStatisticsMapping/jinit_0 this) (jinitfields this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'JvmStatisticsView)] (jinit_0 o) o))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_hashMap (volatile! nil) l_node (volatile! nil)]
        (vreset! l_hashMap (JR/invoke this :jm_toHashMap_0))
        (vreset! l_node (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'JvmStatisticsData "NAME") @l_hashMap))
        @l_node))
(JR/signature 'JvmStatisticsView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



