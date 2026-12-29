/*
 * Created on Feb 8, 2005
 * Created by Alon Rohter
 * Copyright (C) Azureus Software, Inc, All Rights Reserved.
 *
 * This program is free software; you can redistribute it and/or
 * modify it under the terms of the GNU General Public License
 * as published by the Free Software Foundation; either version 2
 * of the License, or (at your option) any later version.
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * You should have received a copy of the GNU General Public License
 * along with this program; if not, write to the Free Software
 * Foundation, Inc., 59 Temple Place - Suite 330, Boston, MA  02111-1307, USA.
 *
 */

package com.biglybt.core.peermanager.messaging;

import com.biglybt.core.networkmanager.RawMessage;

/**
 * Encodes messages into a raw message stream format for sending.
 */
public interface MessageStreamEncoder {

  /**
   * Encode the given message into the raw message output stream format.
   * @param message to encode
   * @return raw messages encoding
   */
  public RawMessage[] encodeMessage( Message message );

  public Message[]
  getSupportedMessages();
}
