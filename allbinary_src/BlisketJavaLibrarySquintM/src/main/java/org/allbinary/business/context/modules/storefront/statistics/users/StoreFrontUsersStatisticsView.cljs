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
;; package org.allbinary.business.context.modules.storefront.statistics.users

(ns StoreFrontUsersStatisticsView (:require-macros [JR]))

(JR/register 'StoreFrontUsersStatisticsView nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :storeFrontUsersStatisticsInterface nil)
  this)

    
(defn jinit_1 [this p_storeFrontUsersStatisticsInterface]
  (let [ l_storeFrontUsersStatisticsInterface (volatile! p_storeFrontUsersStatisticsInterface)]
    nil (jinitfields this)
        (JR/fset this :storeFrontUsersStatisticsInterface @l_storeFrontUsersStatisticsInterface))
  this)

(defn jnew_1 [p_storeFrontUsersStatisticsInterface ]
  (let [o (JR/alloc 'StoreFrontUsersStatisticsView)] (jinit_1 o p_storeFrontUsersStatisticsInterface) o))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_hashMap (volatile! nil) l_node (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/fget this :storeFrontUsersStatisticsInterface) :jm_toHashMap_0))
        (vreset! l_node (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/fget (JR/scall 'StoreFrontUsersStatisticsData :jm_getInstance_0) :NAME) @l_hashMap))
        @l_node))
(JR/signature 'StoreFrontUsersStatisticsView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



