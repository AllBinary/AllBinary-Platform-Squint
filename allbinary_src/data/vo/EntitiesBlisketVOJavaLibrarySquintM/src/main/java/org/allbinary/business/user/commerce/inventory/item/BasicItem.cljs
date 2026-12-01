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
;; package org.allbinary.business.user.commerce.inventory.item

(ns BasicItem (:require-macros [JR]))

(JR/register 'BasicItem nil '[ItemInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :basicItemData nil)
  (JR/fdefault this :itemId nil)
  (JR/fdefault this :number nil)
  (JR/fdefault this :inBaskets nil)
  (JR/fdefault this :weight nil)
  (JR/fdefault this :enabled nil)
  (JR/fdefault this :newOrUsed nil)
  (JR/fdefault this :summary nil)
  (JR/fdefault this :distributor nil)
  (JR/fdefault this :idUsedByDistributor nil)
  (JR/fdefault this :producedBy nil)
  (JR/fdefault this :productionDate nil)
  (JR/fdefault this :startProductionDate nil)
  (JR/fdefault this :description nil)
  (JR/fdefault this :keywords nil)
  (JR/fdefault this :category nil)
  (JR/fdefault this :type nil)
  (JR/fdefault this :smallImage nil)
  (JR/fdefault this :mediumImage nil)
  (JR/fdefault this :largeImage nil)
  (JR/fdefault this :price nil)
  (JR/fdefault this :comment nil)
  (JR/fdefault this :customs nil)
  (JR/fdefault this :downloads nil)
  (JR/fdefault this :groups nil)
  (JR/fdefault this :options nil)
  (JR/fdefault this :permissions nil)
  (JR/fdefault this :specials nil)
  (JR/fdefault this :downloadable false)
  (JR/fdefault this :timeEntered nil)
  (JR/fdefault this :lastModified nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :basicItemData (JR/scall 'BasicItemData :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_itemHashMap]
  (let [ l_itemHashMap (volatile! p_itemHashMap)]
    nil (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRODUCTSEARCHLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "Constructor(HashMap)")))
        (JR/fset this :itemId (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :ID)))
        (JR/fset this :number (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :NUMBER)))
        (JR/fset this :inBaskets (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :INBASKETS)))
        (JR/fset this :weight (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :WEIGHT)))
        (JR/fset this :enabled (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :ENABLE)))
        (JR/fset this :newOrUsed (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :NEWORUSED)))
        (JR/fset this :summary (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :SUMMARY)))
        (JR/fset this :distributor (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :DISTRIBUTOR)))
        (JR/fset this :idUsedByDistributor (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :IDUSEDBYDISTRIBUTOR)))
        (JR/fset this :producedBy (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :PRODUCEDBY)))
        (JR/fset this :productionDate (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :PRODUCTIONDATE)))
        (JR/fset this :startProductionDate (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :STARTPRODUCTIONDATE)))
        (JR/fset this :description (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :DESCRIPTION)))
        (JR/fset this :keywords (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :KEYWORDS)))
        (JR/fset this :category (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :CATEGORY)))
        (JR/fset this :type (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :TYPE)))
        (JR/fset this :smallImage (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :SMALLIMAGE)))
        (JR/fset this :mediumImage (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :MEDIUMIMAGE)))
        (JR/fset this :largeImage (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :LARGEIMAGE)))
        (JR/fset this :timeEntered (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :TIMECREATED)))
        (JR/fset this :lastModified (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED)))
        (JR/fset this :price (Money/jnew_1 (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :PRICE))))
        (JR/fset this :comment (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :COMMENT)))
        (JR/fset this :customs (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :CUSTOMS)))
        (JR/invoke this :jm_setDownloads_1 (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :DOWNLOADS)))
        (JR/fset this :groups (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :GROUPS)))
        (JR/fset this :options (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :OPTIONS)))
        (JR/fset this :permissions (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :PERMISSIONS)))
        (JR/fset this :specials (JR/invoke @l_itemHashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :SPECIALS))))
  this)

(defn jnew_1 [p_itemHashMap ]
  (let [o (JR/alloc 'BasicItem)] (jinit_1 o p_itemHashMap) o))

    
(defn jinit_0 [this]
  (let [ l_EMPTY (volatile! nil)]
    nil (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRODUCTSEARCHLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))))
        (vreset! l_EMPTY (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
        (JR/fset this :itemId (JR/invoke (ProductIdGenerator/jnew_0) :jm_getNext_0))
        (JR/fset this :number (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :ZERO))
        (JR/fset this :inBaskets @l_EMPTY)
        (JR/fset this :weight @l_EMPTY)
        (JR/fset this :enabled @l_EMPTY)
        (JR/fset this :newOrUsed @l_EMPTY)
        (JR/fset this :summary @l_EMPTY)
        (JR/fset this :distributor @l_EMPTY)
        (JR/fset this :idUsedByDistributor @l_EMPTY)
        (JR/fset this :producedBy @l_EMPTY)
        (JR/fset this :productionDate @l_EMPTY)
        (JR/fset this :startProductionDate @l_EMPTY)
        (JR/fset this :description @l_EMPTY)
        (JR/fset this :keywords @l_EMPTY)
        (JR/fset this :category @l_EMPTY)
        (JR/fset this :type @l_EMPTY)
        (JR/fset this :smallImage @l_EMPTY)
        (JR/fset this :mediumImage @l_EMPTY)
        (JR/fset this :largeImage @l_EMPTY)
        (JR/fset this :timeEntered @l_EMPTY)
        (JR/fset this :lastModified @l_EMPTY)
        (JR/fset this :price (Money/jnew_0))
        (JR/fset this :comment @l_EMPTY)
        (JR/fset this :customs @l_EMPTY)
        (JR/invoke this :jm_setDownloads_1 @l_EMPTY)
        (JR/fset this :groups @l_EMPTY)
        (JR/fset this :options @l_EMPTY)
        (JR/fset this :permissions @l_EMPTY)
        (JR/fset this :specials @l_EMPTY))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'BasicItem)] (jinit_0 o) o))

    
(defn jm_setId_1 [this p_itemId]
  (let [ l_itemId (volatile! p_itemId)]
        (JR/fset this :itemId @l_itemId)))
(JR/signature 'BasicItem :jm_setId_1 "Ljava/lang/String;" 'jm_setId_1)

    
(defn jm_setNumber_1 [this p_number]
  (let [ l_number (volatile! p_number)]
        (JR/fset this :number @l_number)))
(JR/signature 'BasicItem :jm_setNumber_1 "Ljava/lang/String;" 'jm_setNumber_1)

    
(defn jm_setInBaskets_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :inBaskets @l_value)))
(JR/signature 'BasicItem :jm_setInBaskets_1 "Ljava/lang/String;" 'jm_setInBaskets_1)

    
(defn jm_setWeight_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :weight @l_value)))
(JR/signature 'BasicItem :jm_setWeight_1 "Ljava/lang/String;" 'jm_setWeight_1)

    
(defn jm_setNewOrUsed_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :newOrUsed @l_value)))
(JR/signature 'BasicItem :jm_setNewOrUsed_1 "Ljava/lang/String;" 'jm_setNewOrUsed_1)

    
(defn jm_setSummary_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :summary @l_value)))
(JR/signature 'BasicItem :jm_setSummary_1 "Ljava/lang/String;" 'jm_setSummary_1)

    
(defn jm_setDistributor_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :distributor @l_value)))
(JR/signature 'BasicItem :jm_setDistributor_1 "Ljava/lang/String;" 'jm_setDistributor_1)

    
(defn jm_setIdUsedByDistributor_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :idUsedByDistributor @l_value)))
(JR/signature 'BasicItem :jm_setIdUsedByDistributor_1 "Ljava/lang/String;" 'jm_setIdUsedByDistributor_1)

    
(defn jm_setProducedBy_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :producedBy @l_value)))
(JR/signature 'BasicItem :jm_setProducedBy_1 "Ljava/lang/String;" 'jm_setProducedBy_1)

    
(defn jm_setProductionDate_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :productionDate @l_value)))
(JR/signature 'BasicItem :jm_setProductionDate_1 "Ljava/lang/String;" 'jm_setProductionDate_1)

    
(defn jm_setStartProductionDate_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :startProductionDate @l_value)))
(JR/signature 'BasicItem :jm_setStartProductionDate_1 "Ljava/lang/String;" 'jm_setStartProductionDate_1)

    
(defn jm_setDescription_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :description @l_value)))
(JR/signature 'BasicItem :jm_setDescription_1 "Ljava/lang/String;" 'jm_setDescription_1)

    
(defn jm_setKeywords_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :keywords @l_value)))
(JR/signature 'BasicItem :jm_setKeywords_1 "Ljava/lang/String;" 'jm_setKeywords_1)

    
(defn jm_setCategory_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :category @l_value)))
(JR/signature 'BasicItem :jm_setCategory_1 "Ljava/lang/String;" 'jm_setCategory_1)

    
(defn jm_setType_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :type @l_value)))
(JR/signature 'BasicItem :jm_setType_1 "Ljava/lang/String;" 'jm_setType_1)

    
(defn jm_setSmallImage_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :smallImage @l_value)))
(JR/signature 'BasicItem :jm_setSmallImage_1 "Ljava/lang/String;" 'jm_setSmallImage_1)

    
(defn jm_setMediumImage_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :mediumImage @l_value)))
(JR/signature 'BasicItem :jm_setMediumImage_1 "Ljava/lang/String;" 'jm_setMediumImage_1)

    
(defn jm_setLargeImage_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :largeImage @l_value)))
(JR/signature 'BasicItem :jm_setLargeImage_1 "Ljava/lang/String;" 'jm_setLargeImage_1)

    
(defn jm_setTimeEntered_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :timeEntered @l_value)))
(JR/signature 'BasicItem :jm_setTimeEntered_1 "Ljava/lang/String;" 'jm_setTimeEntered_1)

    
(defn jm_setLastModified_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :lastModified @l_value)))
(JR/signature 'BasicItem :jm_setLastModified_1 "Ljava/lang/String;" 'jm_setLastModified_1)

    
(defn jm_setPrice_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :price @l_value)))
(JR/signature 'BasicItem :jm_setPrice_1 "Lorg/allbinary/business/user/commerce/money/Money;" 'jm_setPrice_1)

    
(defn jm_setComment_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :comment @l_value)))
(JR/signature 'BasicItem :jm_setComment_1 "Ljava/lang/String;" 'jm_setComment_1)

    
(defn jm_setCustoms_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :customs @l_value)))
(JR/signature 'BasicItem :jm_setCustoms_1 "Ljava/lang/String;" 'jm_setCustoms_1)

    
(defn jm_setDownloads_1 [this p_value]
  (let [ l_value (volatile! p_value) l_downloadInteger (volatile! nil)]
        (JR/fset this :downloads @l_value)
        (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 (JR/fget this :downloads)))
            (do
            (vreset! l_downloadInteger (JR/s (JR/fget this :downloads)))
            (if (not (== (JR/invoke @l_downloadInteger :jm_intValue_0) 0))
                (do
                (JR/invoke this :jm_setDownloadable_1 true)))))))
(JR/signature 'BasicItem :jm_setDownloads_1 "Ljava/lang/String;" 'jm_setDownloads_1)

    
(defn jm_setGroups_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :groups @l_value)))
(JR/signature 'BasicItem :jm_setGroups_1 "Ljava/lang/String;" 'jm_setGroups_1)

    
(defn jm_setOptions_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :options @l_value)))
(JR/signature 'BasicItem :jm_setOptions_1 "Ljava/lang/String;" 'jm_setOptions_1)

    
(defn jm_setPermissions_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :permissions @l_value)))
(JR/signature 'BasicItem :jm_setPermissions_1 "Ljava/lang/String;" 'jm_setPermissions_1)

    
(defn jm_setSpecials_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :specials @l_value)))
(JR/signature 'BasicItem :jm_setSpecials_1 "Ljava/lang/String;" 'jm_setSpecials_1)

    
(defn jm_setEnabled_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :enabled @l_value)))
(JR/signature 'BasicItem :jm_setEnabled_1 "Ljava/lang/String;" 'jm_setEnabled_1)

    
(defn jm_getId_0 [this]
  (let []
        (JR/fget this :itemId)))

    
(defn jm_getNumber_0 [this]
  (let []
        (JR/fget this :number)))

    
(defn jm_getInBaskets_0 [this]
  (let []
        (JR/fget this :inBaskets)))

    
(defn jm_getWeight_0 [this]
  (let []
        (JR/fget this :weight)))

    
(defn jm_getNewOrUsed_0 [this]
  (let []
        (JR/fget this :newOrUsed)))

    
(defn jm_getSummary_0 [this]
  (let []
        (JR/fget this :summary)))

    
(defn jm_getDistributor_0 [this]
  (let []
        (JR/fget this :distributor)))

    
(defn jm_getIdUsedByDistributor_0 [this]
  (let []
        (JR/fget this :idUsedByDistributor)))

    
(defn jm_getProducedBy_0 [this]
  (let []
        (JR/fget this :producedBy)))

    
(defn jm_getProductionDate_0 [this]
  (let []
        (JR/fget this :productionDate)))

    
(defn jm_getStartProductionDate_0 [this]
  (let []
        (JR/fget this :startProductionDate)))

    
(defn jm_getDescription_0 [this]
  (let []
        (JR/fget this :description)))

    
(defn jm_getKeywords_0 [this]
  (let []
        (JR/fget this :keywords)))

    
(defn jm_getCategory_0 [this]
  (let []
        (JR/fget this :category)))

    
(defn jm_getType_0 [this]
  (let []
        (JR/fget this :type)))

    
(defn jm_getSmallImage_0 [this]
  (let []
        (JR/fget this :smallImage)))

    
(defn jm_getMediumImage_0 [this]
  (let []
        (JR/fget this :mediumImage)))

    
(defn jm_getLargeImage_0 [this]
  (let []
        (JR/fget this :largeImage)))

    
(defn jm_getTimeEntered_0 [this]
  (let []
        (JR/fget this :timeEntered)))

    
(defn jm_getLastModified_0 [this]
  (let []
        (JR/fget this :lastModified)))

    
(defn jm_getPrice_0 [this]
  (let []
        (JR/fget this :price)))

    
(defn jm_getComment_0 [this]
  (let []
        (JR/fget this :comment)))

    
(defn jm_getCustoms_0 [this]
  (let []
        (JR/fget this :customs)))

    
(defn jm_getDownloads_0 [this]
  (let []
        (JR/fget this :downloads)))

    
(defn jm_getGroups_0 [this]
  (let []
        (JR/fget this :groups)))

    
(defn jm_getOptions_0 [this]
  (let []
        (JR/fget this :options)))

    
(defn jm_getPermissions_0 [this]
  (let []
        (JR/fget this :permissions)))

    
(defn jm_getSpecials_0 [this]
  (let []
        (JR/fget this :specials)))

    
(defn jm_setDownloadable_1 [this p_downloadable]
  (let [ l_downloadable (volatile! p_downloadable)]
        (JR/fset this :downloadable @l_downloadable)))
(JR/signature 'BasicItem :jm_setDownloadable_1 "Z" 'jm_setDownloadable_1)

    
(defn jm_isDownloadable_0 [this]
  (let []
        (JR/fget this :downloadable)))

    
(defn jm_getEnabled_0 [this]
  (let []
        (JR/fget this :enabled)))

    
(defn jm_getTotal_0 [this]
  (let [ l_itemTotal (volatile! nil)]
        (vreset! l_itemTotal (Money/jnew_1 (JR/fget this :price)))
        (JR/invoke @l_itemTotal :jm_multiply_1 (JR/invoke (long (JR/fget this :number)) :jm_intValue_0))
        @l_itemTotal))

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil) l_calendar (volatile! nil) l_time (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRODUCTSEARCHLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "toHashMap")))
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :ID) (JR/fget this :itemId))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :NUMBER) (JR/fget this :number))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :INBASKETS) (JR/fget this :inBaskets))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :WEIGHT) (JR/fget this :weight))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :ENABLE) (JR/fget this :enabled))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :NEWORUSED) (JR/fget this :newOrUsed))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :SUMMARY) (JR/fget this :summary))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :DISTRIBUTOR) (JR/fget this :distributor))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :IDUSEDBYDISTRIBUTOR) (JR/fget this :idUsedByDistributor))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :PRODUCEDBY) (JR/fget this :producedBy))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :PRODUCTIONDATE) (JR/fget this :productionDate))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :STARTPRODUCTIONDATE) (JR/fget this :startProductionDate))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :DESCRIPTION) (JR/fget this :description))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :KEYWORDS) (JR/fget this :keywords))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :CATEGORY) (JR/fget this :category))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :TYPE) (JR/fget this :type))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :SMALLIMAGE) (JR/fget this :smallImage))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :MEDIUMIMAGE) (JR/fget this :mediumImage))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :LARGEIMAGE) (JR/fget this :largeImage))
        (vreset! l_calendar (java.util.Calendar/getInstance))
        (vreset! l_time (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0))))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED) @l_time)
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :PRICE) (JR/to-string-of (JR/fget this :price)))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :COMMENT) (JR/fget this :comment))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :CUSTOMS) (JR/fget this :customs))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :DOWNLOADS) (JR/invoke this :jm_getDownloads_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :GROUPS) (JR/fget this :groups))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :OPTIONS) (JR/fget this :options))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :PERMISSIONS) (JR/fget this :permissions))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :SPECIALS) (JR/fget this :specials))
        @l_hashMap))

    
(defn jm_toVector_0 [this]
  (let [ l_values (volatile! nil) l_calendar (volatile! nil) l_time (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRODUCTSEARCHLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "toVector")))
        (vreset! l_values (BasicArrayListD/jnew_0))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :itemId))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :number))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :inBaskets))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :weight))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :enabled))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :newOrUsed))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :summary))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :distributor))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :idUsedByDistributor))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :producedBy))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :productionDate))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :startProductionDate))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :description))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :keywords))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :category))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :type))
        (JR/invoke @l_values :jm_add_1 (JR/invoke this :jm_getSmallImage_0))
        (JR/invoke @l_values :jm_add_1 (JR/invoke this :jm_getMediumImage_0))
        (JR/invoke @l_values :jm_add_1 (JR/invoke this :jm_getLargeImage_0))
        (vreset! l_calendar (java.util.Calendar/getInstance))
        (vreset! l_time (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0))))
        (JR/invoke @l_values :jm_add_1 @l_time)
        (JR/invoke @l_values :jm_add_1 @l_time)
        (JR/invoke @l_values :jm_add_1 (JR/to-string-of (JR/fget this :price)))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :comment))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :customs))
        (JR/invoke @l_values :jm_add_1 (JR/invoke this :jm_getDownloads_0))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :groups))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :options))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :permissions))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :specials))
        @l_values))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/invoke this :jm_getId_0)))



