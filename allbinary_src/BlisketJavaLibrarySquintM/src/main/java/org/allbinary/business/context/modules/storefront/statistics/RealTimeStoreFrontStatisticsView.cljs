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
;; package org.allbinary.business.context.modules.storefront.statistics

(ns RealTimeStoreFrontStatisticsView (:require-macros [JR]))

(JR/register 'RealTimeStoreFrontStatisticsView nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :storeFrontStatisticsInterface nil)
  (JR/fdefault this :userRole nil)
  this)

    
(defn jinit_2 [this p_storeFrontStatisticsInterface p_userRole]
  (let [ l_storeFrontStatisticsInterface (volatile! p_storeFrontStatisticsInterface) l_userRole (volatile! p_userRole)]
    nil (jinitfields this)
        (JR/fset this :storeFrontStatisticsInterface @l_storeFrontStatisticsInterface)
        (JR/fset this :userRole @l_userRole))
  this)

(defn jnew_2 [p_storeFrontStatisticsInterface p_userRole ]
  (let [o (JR/alloc 'RealTimeStoreFrontStatisticsView)] (jinit_2 o p_storeFrontStatisticsInterface p_userRole) o))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_storeFrontAdvertisementsStatisticsInterface (volatile! nil) l_storeFrontAdvertisementsStatisticsDomNodeInterface (volatile! nil) l_storeFrontInventoryStatisticsInterface (volatile! nil) l_storeFrontInventoryStatisticsDomNodeInterface (volatile! nil) l_storeFrontOrdersHistoryStatisticsInterface (volatile! nil) l_storeFrontOrdersHistoryStatisticsDomNodeInterface (volatile! nil) l_storeFrontUsersStatisticsInterface (volatile! nil) l_storeFrontUsersStatisticsDomNodeInterface (volatile! nil)]
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/fget (JR/scall 'StoreFrontStatisticsData :jm_getInstance_0) :NAME)))
        (vreset! l_storeFrontAdvertisementsStatisticsInterface (JR/invoke (JR/fget this :storeFrontStatisticsInterface) :jm_getAdvertisements_0))
        (vreset! l_storeFrontAdvertisementsStatisticsDomNodeInterface (StoreFrontAdvertisementsStatisticsView/jnew_1 @l_storeFrontAdvertisementsStatisticsInterface))
        (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_storeFrontAdvertisementsStatisticsDomNodeInterface :jm_toXmlNode_1 @l_document))
        (vreset! l_storeFrontInventoryStatisticsInterface (JR/invoke (JR/fget this :storeFrontStatisticsInterface) :jm_getInventory_0))
        (vreset! l_storeFrontInventoryStatisticsDomNodeInterface (StoreFrontInventoryStatisticsView/jnew_1 @l_storeFrontInventoryStatisticsInterface))
        (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_storeFrontInventoryStatisticsDomNodeInterface :jm_toXmlNode_1 @l_document))
        (vreset! l_storeFrontOrdersHistoryStatisticsInterface (JR/invoke (JR/fget this :storeFrontStatisticsInterface) :jm_getOrders_0))
        (vreset! l_storeFrontOrdersHistoryStatisticsDomNodeInterface (StoreFrontOrdersHistoryStatisticsView/jnew_1 @l_storeFrontOrdersHistoryStatisticsInterface))
        (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_storeFrontOrdersHistoryStatisticsDomNodeInterface :jm_toXmlNode_1 @l_document))
        (if (JR/eq (JR/fget this :userRole) (JR/fget (JR/scall 'UserRoleFactory :jm_getInstance_0) :ADMINISTRATOR))
            (do
            (vreset! l_storeFrontUsersStatisticsInterface (JR/invoke (JR/fget this :storeFrontStatisticsInterface) :jm_getUsers_0))
            (vreset! l_storeFrontUsersStatisticsDomNodeInterface (StoreFrontUsersStatisticsView/jnew_1 @l_storeFrontUsersStatisticsInterface))
            (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_storeFrontUsersStatisticsDomNodeInterface :jm_toXmlNode_1 @l_document))))
        @l_node))
(JR/signature 'RealTimeStoreFrontStatisticsView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



