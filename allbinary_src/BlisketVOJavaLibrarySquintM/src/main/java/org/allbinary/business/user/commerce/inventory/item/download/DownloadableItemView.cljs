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
;; package org.allbinary.business.user.commerce.inventory.item.download

(ns DownloadableItemView (:require-macros [JR]))

(JR/register 'DownloadableItemView nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :downloadableItem nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_downloadableItem]
  (let [ l_downloadableItem (volatile! p_downloadableItem)]
    nil (jinitfields this)
        (JR/fset this :downloadableItem @l_downloadableItem))
  this)

(defn jnew_1 [p_downloadableItem ]
  (let [o (JR/alloc 'DownloadableItemView)] (jinit_1 o p_downloadableItem) o))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_hashMap (volatile! nil) l_totalTime (volatile! nil) l_calendar (volatile! nil) l_year (volatile! nil) l_month (volatile! nil) l_day (volatile! nil) l_hour (volatile! nil) l_minute (volatile! nil) l_second (volatile! nil) l_yearDelta (volatile! nil) l_monthDelta (volatile! nil) l_dayDelta (volatile! nil) l_hourDelta (volatile! nil) l_minuteDelta (volatile! nil) l_secondDelta (volatile! nil) l_keySet (volatile! nil) l_node (volatile! nil) l_stringUtil (volatile! nil) l_nameArray (volatile! nil) l_size (volatile! nil) l_name (volatile! nil) l_value (volatile! nil) l_index (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRODUCTSEARCHLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "toXmlNode")))
        (vreset! l_hashMap (JR/invoke (JR/fget this :downloadableItem) :jm_toHashMap_0))
        (vreset! l_totalTime (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getValidTime_0) :jm_longValue_0))
        (vreset! l_calendar (java.util.Calendar/getInstance))
        (vreset! l_year (JR/invoke @l_calendar :jm_get_1 java.util.Calendar/YEAR))
        (vreset! l_month (JR/invoke @l_calendar :jm_get_1 java.util.Calendar/MONTH))
        (vreset! l_day (JR/invoke @l_calendar :jm_get_1 java.util.Calendar/DAY_OF_MONTH))
        (vreset! l_hour (JR/invoke @l_calendar :jm_get_1 java.util.Calendar/HOUR))
        (vreset! l_minute (JR/invoke @l_calendar :jm_get_1 java.util.Calendar/MINUTE))
        (vreset! l_second (JR/invoke @l_calendar :jm_get_1 java.util.Calendar/SECOND))
        (JR/invoke @l_calendar :jm_setTimeInMillis_1 (JR/unchecked-add (JR/invoke @l_calendar :jm_getTimeInMillis_0) @l_totalTime))
        (vreset! l_yearDelta (JR/invoke @l_calendar :jm_get_1 java.util.Calendar/YEAR))
        (vreset! l_monthDelta (JR/invoke @l_calendar :jm_get_1 java.util.Calendar/MONTH))
        (vreset! l_dayDelta (JR/invoke @l_calendar :jm_get_1 java.util.Calendar/DAY_OF_MONTH))
        (vreset! l_hourDelta (JR/invoke @l_calendar :jm_get_1 java.util.Calendar/HOUR))
        (vreset! l_minuteDelta (JR/invoke @l_calendar :jm_get_1 java.util.Calendar/MINUTE))
        (vreset! l_secondDelta (JR/invoke @l_calendar :jm_get_1 java.util.Calendar/SECOND))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'DownloadItemData "VALID_TIME_YEARS") (JR/s (int (JR/unchecked-subtract @l_yearDelta @l_year))))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'DownloadItemData "VALID_TIME_MONTHS") (JR/s (int (JR/unchecked-subtract @l_monthDelta @l_month))))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'DownloadItemData "VALID_TIME_DAYS") (JR/s (int (JR/unchecked-subtract @l_dayDelta @l_day))))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'DownloadItemData "VALID_TIME_HOURS") (JR/s (int (JR/unchecked-subtract @l_hourDelta @l_hour))))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'DownloadItemData "VALID_TIME_MINUTES") (JR/s (int (JR/unchecked-subtract @l_minuteDelta @l_minute))))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'DownloadItemData "VALID_TIME_SECONDS") (JR/s (int (JR/unchecked-subtract @l_secondDelta @l_second))))
        (vreset! l_keySet (JR/invoke @l_hashMap :jm_keySet_0))
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/sget 'DownloadItemData "NAME")))
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (vreset! l_nameArray (JR/invoke @l_keySet :jm_toArray_0))
        (vreset! l_size (JR/alen @l_nameArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_name (JR/aget* @l_nameArray @l_index))
            (vreset! l_value (JR/invoke @l_hashMap :jm_get_1 @l_name))
            (vreset! l_value (JR/invoke @l_stringUtil :jm_getNonNull_1 @l_value))
            (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document @l_name @l_value))))
        @l_node))
(JR/signature 'DownloadableItemView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_toXmlDoc_0 [this]
  (let []
        nil))

    
(defn jm_view_0 [this]
  (let []
        nil))



